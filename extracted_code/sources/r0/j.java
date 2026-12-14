package r0;

import Rj.InterfaceC0848d;
import android.util.Log;
import com.adjust.sdk.Constants;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.StringWriter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.encoding.Encoder;
import org.json.JSONObject;
import sl.InterfaceC4815a;
import ug.P;
import vl.InterfaceC5072a;
import wl.AbstractC5140b;
import wl.AbstractC5155i0;

/* loaded from: classes3.dex */
public abstract class j {
    public static void b(InputStream inputStream) {
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
                Log.e("Utils", "Exception when closing the 'Closeable'.");
            }
        }
    }

    public static final InterfaceC4815a c(AbstractC5140b abstractC5140b, InterfaceC5072a interfaceC5072a, String str) {
        Intrinsics.d(abstractC5140b, "<this>");
        InterfaceC4815a a2 = abstractC5140b.a(interfaceC5072a, str);
        if (a2 != null) {
            return a2;
        }
        AbstractC5155i0.k(abstractC5140b.c(), str);
        throw null;
    }

    public static final sl.i d(AbstractC5140b abstractC5140b, Encoder encoder, Object value) {
        Intrinsics.d(abstractC5140b, "<this>");
        Intrinsics.d(value, "value");
        sl.i b7 = abstractC5140b.b(encoder, value);
        if (b7 != null) {
            return b7;
        }
        InterfaceC0848d b8 = kotlin.jvm.internal.w.f50902a.b(value.getClass());
        InterfaceC0848d baseClass = abstractC5140b.c();
        Intrinsics.d(baseClass, "baseClass");
        String v10 = b8.v();
        if (v10 == null) {
            v10 = String.valueOf(b8);
        }
        AbstractC5155i0.k(baseClass, v10);
        throw null;
    }

    public static HashMap e(HashMap hashMap) {
        HashMap hashMap2 = new HashMap();
        for (Map.Entry entry : hashMap.entrySet()) {
            hashMap2.put(f((String) entry.getKey()), entry.getValue());
        }
        return hashMap2;
    }

    public static String f(String str) {
        int i10 = 0;
        if (str.length() > 0) {
            while (str.charAt(i10) == '/') {
                i10++;
            }
        }
        return "/" + str.substring(i10);
    }

    public static P g(List list) {
        Object obj = list.get(0);
        Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.String");
        return new P((String) obj);
    }

    public static String h(String str, JSONObject jSONObject) {
        if (jSONObject.has(str)) {
            return jSONObject.getString(str);
        }
        return null;
    }

    public static uf.b i(String str, String str2) {
        uf.b bVar = uf.b.f55495c;
        uf.b bVar2 = uf.b.f55496d;
        uf.b bVar3 = uf.b.f55497e;
        uf.b bVar4 = uf.b.f55498f;
        uf.b bVar5 = uf.b.f55494b;
        if (str == null) {
            if (str2 != null) {
                if (str2.contains("connect-drcn")) {
                    return bVar;
                }
                if (str2.contains("connect-dre")) {
                    return bVar2;
                }
                if (str2.contains("connect-drru")) {
                    return bVar3;
                }
                if (str2.contains("connect-dra")) {
                    return bVar4;
                }
            }
            return bVar5;
        }
        switch (str) {
            case "CN":
                return bVar;
            case "DE":
                return bVar2;
            case "RU":
                return bVar3;
            case "SG":
                return bVar4;
            default:
                return bVar5;
        }
    }

    public static String j(InputStream inputStream) {
        StringWriter stringWriter = new StringWriter();
        InputStreamReader inputStreamReader = new InputStreamReader(inputStream, Constants.ENCODING);
        char[] cArr = new char[4096];
        while (true) {
            int read = inputStreamReader.read(cArr);
            if (-1 == read) {
                return stringWriter.toString();
            }
            stringWriter.write(cArr, 0, read);
        }
    }

    public abstract void a();
}
