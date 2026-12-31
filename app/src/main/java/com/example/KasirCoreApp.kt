package com.example

import android.app.Application
import coil.ImageLoader
import coil.ImageLoaderFactory
import coil.decode.SvgDecoder
import com.example.data.AppDatabase
import com.example.data.KasirRepository

class KasirCoreApp : Application(), ImageLoaderFactory {
    val database: AppDatabase by lazy { AppDatabase.getInstance(this) }
    val repository: KasirRepository by lazy { KasirRepository(this, database) }

    override fun newImageLoader(): ImageLoader =
        ImageLoader.Builder(this)
            .components {
                add(SvgDecoder.Factory())
            }
            .crossfade(true)
            .build()
}
