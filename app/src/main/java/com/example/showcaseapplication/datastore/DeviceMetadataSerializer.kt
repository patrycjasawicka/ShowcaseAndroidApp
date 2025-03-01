package com.example.showcaseapplication.datastore

import androidx.datastore.core.CorruptionException
import androidx.datastore.core.Serializer
import com.example.showcaseapplication.DeviceMetadata
import com.google.protobuf.InvalidProtocolBufferException
import java.io.InputStream
import java.io.OutputStream

object DeviceMetadataSerializer : Serializer<DeviceMetadata> {
    override val defaultValue: DeviceMetadata = DeviceMetadata.getDefaultInstance()

    override suspend fun readFrom(input: InputStream): DeviceMetadata {
        return try {
            DeviceMetadata.parseFrom(input)
        } catch (e: InvalidProtocolBufferException) {
            throw CorruptionException("Cannot read proto.", e)
        }
    }

    override suspend fun writeTo(t: DeviceMetadata, output: OutputStream) {
        t.writeTo(output)
    }
}
