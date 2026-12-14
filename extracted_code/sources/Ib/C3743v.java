package ib;

import android.util.JsonReader;
import android.util.JsonToken;
import java.io.BufferedReader;
import java.io.IOException;

/* renamed from: ib.v, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3743v {

    /* renamed from: a, reason: collision with root package name */
    public final long f47112a;

    public C3743v(long j10) {
        this.f47112a = j10;
    }

    public static C3743v a(BufferedReader bufferedReader) {
        JsonReader jsonReader = new JsonReader(bufferedReader);
        try {
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                if (jsonReader.nextName().equals("nextRequestWaitMillis")) {
                    return jsonReader.peek() == JsonToken.STRING ? new C3743v(Long.parseLong(jsonReader.nextString())) : new C3743v(jsonReader.nextLong());
                }
                jsonReader.skipValue();
            }
            throw new IOException("Response is missing nextRequestWaitMillis field.");
        } finally {
            jsonReader.close();
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof C3743v) && this.f47112a == ((C3743v) obj).f47112a;
    }

    public final int hashCode() {
        long j10 = this.f47112a;
        return ((int) ((j10 >>> 32) ^ j10)) ^ 1000003;
    }

    public final String toString() {
        return Rh.C.l(this.f47112a, "}", new StringBuilder("LogResponse{nextRequestWaitMillis="));
    }
}
