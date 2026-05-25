package com.example.pr20

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener


class MainActivity : AppCompatActivity() {
    private var editMessage: EditText? = null
    private var btnSend: Button? = null
    private var tvData: TextView? = null

    private var mDatabase: DatabaseReference? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        editMessage = findViewById<EditText?>(R.id.editMessage)
        btnSend = findViewById<Button?>(R.id.btnSend)
        tvData = findViewById<TextView?>(R.id.tvData)


        mDatabase = FirebaseDatabase.getInstance().getReference()


        btnSend!!.setOnClickListener(object : View.OnClickListener {
            override fun onClick(v: View?) {
                val msg = editMessage!!.getText().toString().trim { it <= ' ' }
                if (!msg.isEmpty()) {
                    mDatabase!!.child("message").setValue(msg)
                    editMessage!!.setText("")
                }
            }
        })


        mDatabase!!.child("message").addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val value = snapshot.getValue<String?>(String::class.java)
                if (value != null) {
                    tvData!!.setText("Последнее сообщение: " + value)
                } else {
                    tvData!!.setText("Нет данных")
                }
            }

            override fun onCancelled(error: DatabaseError) {
                tvData!!.setText("Ошибка: " + error.getMessage())
            }
        })
    }
}