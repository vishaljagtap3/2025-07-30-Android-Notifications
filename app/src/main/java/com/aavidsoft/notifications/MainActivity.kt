package com.aavidsoft.notifications

import android.annotation.SuppressLint
import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.NotificationChannelCompat
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat

class MainActivity : AppCompatActivity() {

    private lateinit var btnSimpleNotification: Button
    private lateinit var notificationManager: NotificationManagerCompat

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)
        initViews()
        initListeners()

        /*notificationManager =
            getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager*/
        notificationManager = NotificationManagerCompat.from(this)
        initNotificationChannels()

    }

    private fun initNotificationChannels() {
        //api 26 onwards
        /*val jobUpdatesChannel = NotificationChannel(
            "job-updates", "Job Updates", NotificationManager.IMPORTANCE_HIGH
        )*/

        notificationManager.createNotificationChannel(
            NotificationChannelCompat
                .Builder("job-updates", NotificationManager.IMPORTANCE_HIGH)
                .setName("Job Updates")
                .build()
        )

        notificationManager.createNotificationChannel(
            NotificationChannelCompat
                .Builder("new-launches", NotificationManager.IMPORTANCE_HIGH)
                .setName("New Launches")
                .build()
        )
    }

    private fun initListeners() {
        btnSimpleNotification.setOnClickListener(BtnSimpleNotificationClickListener())
    }

    private inner class BtnSimpleNotificationClickListener : View.OnClickListener {
        @SuppressLint("MissingPermission")
        override fun onClick(v: View?) {

            val notificationBuilder = NotificationCompat.Builder(this@MainActivity, "job-updates")
            notificationBuilder.setContentTitle("BitCode Updates!")
            notificationBuilder.setContentText("You got selected at BitCode....")
            notificationBuilder.setTicker("Something important popped up...")
            notificationBuilder.setColor(Color.RED)
            notificationBuilder.setSmallIcon(R.mipmap.ic_launcher)
            notificationBuilder.setOngoing(true)
            notificationBuilder.setAutoCancel(true)

            val intent = Intent(this@MainActivity, HomeActivity::class.java)
            val pendingIntent = PendingIntent.getActivity(
                this@MainActivity,
                1,
                intent,
                PendingIntent.FLAG_IMMUTABLE
            )
            notificationBuilder.setContentIntent(pendingIntent)

            val notification = notificationBuilder.build()

            notificationManager.notify(101, notification)

        }
    }

    private fun initViews() {
        btnSimpleNotification = findViewById(R.id.btnSimpleNotification)
    }
}