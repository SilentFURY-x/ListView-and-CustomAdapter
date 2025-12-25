package com.fury.listviewandrecyclerview

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView

class CustomAdapter(private val context: Context, private val dataList: List<UserModel>) : BaseAdapter() {

    override fun getCount(): Int = dataList.size

    override fun getItem(position: Int): Any = dataList[position]

    override fun getItemId(position: Int): Long = position.toLong()

    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {
        // 1. Inflate Layout
        val view = convertView ?: LayoutInflater.from(context).inflate(R.layout.custom_row_item, parent, false)

        // 2. Find Views
        val textView = view.findViewById<TextView>(R.id.textView)
        val imageView = view.findViewById<ImageView>(R.id.imageView)
        val button = view.findViewById<Button>(R.id.button2)

        // 3. Get the specific user object for this row
        val currentUser = dataList[position]

        // 4. Set Name
        textView.text = currentUser.name

        // 5. Set Image based on DATA (Not View State)
        // This fixes the glitch because we reset the image correctly every time the row is drawn.
        if (currentUser.isImageChanged) {
            imageView.setImageResource(R.drawable.spidey) // The "New" Image
        } else {
            imageView.setImageResource(R.drawable.captain_america) // The "Default" Image
        }

        // 6. Handle Click
        button.setOnClickListener {
            // Toggle the boolean in the DATA model
            currentUser.isImageChanged = !currentUser.isImageChanged

            // Tell the ListView to refresh immediately
            notifyDataSetChanged()
        }

        return view
    }
}