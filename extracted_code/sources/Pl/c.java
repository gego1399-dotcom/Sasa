package Pl;

import Gl.A;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.collections.y;

/* loaded from: classes.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public static final CopyOnWriteArraySet f12510a = new CopyOnWriteArraySet();

    /* renamed from: b, reason: collision with root package name */
    public static final Map f12511b;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Package r22 = A.class.getPackage();
        String name = r22 != null ? r22.getName() : null;
        if (name != null) {
            linkedHashMap.put(name, "OkHttp");
        }
        linkedHashMap.put(A.class.getName(), "okhttp.OkHttpClient");
        linkedHashMap.put(Nl.g.class.getName(), "okhttp.Http2");
        linkedHashMap.put(Jl.e.class.getName(), "okhttp.TaskRunner");
        linkedHashMap.put("okhttp3.mockwebserver.MockWebServer", "okhttp.MockWebServer");
        f12511b = y.y(linkedHashMap);
    }
}
