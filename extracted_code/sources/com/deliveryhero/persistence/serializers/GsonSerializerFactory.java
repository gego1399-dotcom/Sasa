package com.deliveryhero.persistence.serializers;

import com.deliveryhero.perseus.common.PerseusRetrofitBuilder;
import com.google.gson.j;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;

/* loaded from: classes3.dex */
public class GsonSerializerFactory {
    private static SerializerInterface createSerializerWithDateFormat(String str) {
        j jVar = new j();
        jVar.f33334h = str;
        return new GsonSerializer(jVar.a());
    }

    public static SerializerInterface createSerializerWithTimeStampDateFormat() {
        return createSerializerWithDateFormat(PerseusRetrofitBuilder.DATE_FORMAT_DATE_TIME);
    }

    public static <T> T deSerialize(String str, TypeToken<T> typeToken) {
        for (String str2 : getDateFormats()) {
            try {
                return (T) createSerializerWithDateFormat(str2).deSerialize(str, typeToken);
            } catch (Exception unused) {
            }
        }
        return null;
    }

    private static String[] getDateFormats() {
        return new String[]{"yyyy-MM-dd hh:mm:ss a", PerseusRetrofitBuilder.DATE_FORMAT_DATE_TIME, "MMM dd, yyyy hh:mm:ss a", "MMM dd, yyyy HH:mm:ss"};
    }

    public static String serialize(Object obj) {
        return createSerializerWithTimeStampDateFormat().serialize(obj);
    }

    public static <T> T deSerialize(String str, Type type) {
        for (String str2 : getDateFormats()) {
            try {
                return (T) createSerializerWithDateFormat(str2).deSerialize(str, type);
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public static <T> T deSerialize(String str, Class<T> cls) {
        for (String str2 : getDateFormats()) {
            try {
                return (T) createSerializerWithDateFormat(str2).deSerialize(str, (Class) cls);
            } catch (Exception unused) {
            }
        }
        return null;
    }
}
