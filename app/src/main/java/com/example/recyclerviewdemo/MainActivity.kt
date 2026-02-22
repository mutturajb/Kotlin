package com.example.recyclerviewdemo

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SearchView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import java.util.Locale

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var dataList: ArrayList<DataClass>
    private lateinit var imageList: Array<Int>
    private lateinit var titleList: Array<String>
    private lateinit var descList: Array<String>
    private lateinit var detailImageList: Array<Int>
    private lateinit var myAdapter: AdapterClass
    private lateinit var searchView: SearchView
    private lateinit var searchList: ArrayList<DataClass>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        imageList = arrayOf(
            R.drawable.list_detail,
            R.drawable.check_detail,
            R.drawable.image_detail,
            R.drawable.toggle_detail,
            R.drawable.date_detail,
            R.drawable.rating_detail,
            R.drawable.time_detail,
            R.drawable.text_detail,
            R.drawable.edit_detail,
            R.drawable.camera_detail
        )

        titleList = arrayOf(
            "ListView", "CheckBox", "ImageView", "Toggle Switch", "Date Picker",
            "Rating Bar", "Time Picker", "TextView", "EditText", "Camera",
            "Test1", "Test2", "Test3", "Test4", "Test5", "Test6", "Test7", "Test8", "Test9", "Test10"
        )

        descList = arrayOf(
            getString(R.string.listview), getString(R.string.checkbox), getString(R.string.imageview),
            getString(R.string.toggle), getString(R.string.date), getString(R.string.rating),
            getString(R.string.time), getString(R.string.textview), getString(R.string.edit),
            getString(R.string.camera), getString(R.string.camera), getString(R.string.camera),
            getString(R.string.camera), getString(R.string.camera), getString(R.string.camera),
            getString(R.string.camera), getString(R.string.camera), getString(R.string.camera),
            getString(R.string.camera), getString(R.string.camera)
        )

        detailImageList = arrayOf(
            R.drawable.list_detail, R.drawable.check_detail, R.drawable.image_detail,
            R.drawable.toggle_detail, R.drawable.date_detail, R.drawable.rating_detail,
            R.drawable.time_detail, R.drawable.text_detail, R.drawable.edit_detail,
            R.drawable.camera_detail, R.drawable.camera_detail, R.drawable.camera_detail,
            R.drawable.camera_detail, R.drawable.camera_detail, R.drawable.camera_detail,
            R.drawable.camera_detail, R.drawable.camera_detail, R.drawable.camera_detail,
            R.drawable.camera_detail, R.drawable.camera_detail
        )

        recyclerView = findViewById(R.id.recyclerView)
        searchView = findViewById(R.id.search)
        
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.setHasFixedSize(true)
        
        dataList = arrayListOf<DataClass>()
        searchList = arrayListOf<DataClass>()
        
        getData()

        myAdapter = AdapterClass(searchList)
        recyclerView.adapter = myAdapter
        
        myAdapter.onItemClick = {
            val intent = Intent(this, DetailActivity::class.java)
            intent.putExtra("android", it)
            startActivity(intent)
        }

        searchView.clearFocus()
        searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                searchView.clearFocus()
                return true
            }

            override fun onQueryTextChange(newText: String?): Boolean {
                searchList.clear()
                val searchText = newText?.lowercase(Locale.getDefault()) ?: ""
                if (searchText.isNotEmpty()) {
                    dataList.forEach {
                        if (it.dataTitle.lowercase(Locale.getDefault()).contains(searchText)) {
                            searchList.add(it)
                        }
                    }
                } else {
                    searchList.addAll(dataList)
                }
                myAdapter.notifyDataSetChanged()
                return false
            }
        })
    }

    private fun getData() {
        // Iterate through titleList to ensure we add all 20 items so it can scroll
        for (i in titleList.indices) {
            val dataClass = DataClass(
                imageList[i % imageList.size],
                titleList[i],
                descList[i],
                detailImageList[i]
            )
            dataList.add(dataClass)
        }
        searchList.addAll(dataList)
    }
}