package Oa;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;
import yl.t;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f11264a;

    public b(int i10) {
        switch (i10) {
            case 1:
                this.f11264a = new ConcurrentHashMap(16);
                break;
            default:
                this.f11264a = new ConcurrentHashMap();
                break;
        }
    }

    public Object a(SerialDescriptor descriptor, t tVar) {
        Intrinsics.d(descriptor, "descriptor");
        Map map = (Map) this.f11264a.get(descriptor);
        Object obj = map != null ? map.get(tVar) : null;
        if (obj == null) {
            return null;
        }
        return obj;
    }
}
