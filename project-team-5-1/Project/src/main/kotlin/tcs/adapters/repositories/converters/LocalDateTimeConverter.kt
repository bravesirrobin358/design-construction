package tcs.adapters.repositories.converters

import com.google.cloud.Timestamp
import java.time.LocalDateTime
import java.time.ZoneId

class LocalDateTimeConverter {
    companion object {
        fun toLocalDateTime(timestamp: Timestamp): LocalDateTime {
            return LocalDateTime.ofInstant(timestamp.toDate().toInstant(), ZoneId.systemDefault())
        }

        fun toTimestamp(localDateTime: LocalDateTime): Timestamp {
            val instant = localDateTime.atZone(ZoneId.systemDefault()).toInstant()
            return Timestamp.ofTimeSecondsAndNanos(instant.epochSecond, instant.nano)
        }
    }
}