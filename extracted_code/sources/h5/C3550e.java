package h5;

import C3.h;
import coil.memory.MemoryCache$Key;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.W2;
import com.google.android.recaptcha.internal.I7;
import dc.C2914i0;
import i4.C3689h;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import nc.C4372c0;
import nc.C4390i0;
import nc.C4395k;
import nc.E1;
import nc.S;
import q4.InterfaceC4645c;
import y.C5278v;

/* renamed from: h5.e, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3550e extends C5278v {

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f46153g = 0;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f46154h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3550e(C4372c0 c4372c0) {
        super(20);
        this.f46154h = c4372c0;
    }

    @Override // y.C5278v
    public Object a(Object obj) {
        LinkedHashMap linkedHashMap;
        switch (this.f46153g) {
            case 1:
                String key = (String) obj;
                Intrinsics.d(key, "key");
                return ((C3689h) this.f46154h).f46883a.p2(key);
            case 2:
                String str = (String) obj;
                Preconditions.checkNotEmpty(str);
                C4372c0 c4372c0 = (C4372c0) this.f46154h;
                c4372c0.C();
                Preconditions.checkNotEmpty(str);
                C4395k c4395k = c4372c0.f52883c.f52282d;
                E1.U(c4395k);
                C2914i0 J02 = c4395k.J0(str);
                if (J02 == null) {
                    return null;
                }
                S s6 = ((C4390i0) c4372c0.f50144b).f52673g;
                C4390i0.m(s6);
                s6.f52434o.c(str, "Populate EES config from database on cache miss. appId");
                c4372c0.J(str, c4372c0.K(str, (byte[]) J02.f42130b));
                C3550e c3550e = c4372c0.f52589l;
                synchronized (c3550e.f57954c) {
                    Set entrySet = c3550e.f57953b.f11127a.entrySet();
                    Intrinsics.c(entrySet, "<get-entries>(...)");
                    linkedHashMap = new LinkedHashMap(entrySet.size());
                    Set<Map.Entry> entrySet2 = c3550e.f57953b.f11127a.entrySet();
                    Intrinsics.c(entrySet2, "<get-entries>(...)");
                    for (Map.Entry entry : entrySet2) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                return (W2) linkedHashMap.get(str);
            default:
                return super.a(obj);
        }
    }

    @Override // y.C5278v
    public void b(boolean z5, Object obj, Object obj2, Object obj3) {
        switch (this.f46153g) {
            case 0:
                C3549d c3549d = (C3549d) obj2;
                ((h) ((I7) this.f46154h).f31782a).f((MemoryCache$Key) obj, c3549d.f46150a, c3549d.f46151b, c3549d.f46152c);
                break;
            case 1:
                Object key = (String) obj;
                InterfaceC4645c oldValue = (InterfaceC4645c) obj2;
                Intrinsics.d(key, "key");
                Intrinsics.d(oldValue, "oldValue");
                oldValue.close();
                super.b(z5, key, oldValue, (InterfaceC4645c) obj3);
                break;
            default:
                super.b(z5, obj, obj2, obj3);
                break;
        }
    }

    @Override // y.C5278v
    public int g(Object obj, Object obj2) {
        switch (this.f46153g) {
            case 0:
                return ((C3549d) obj2).f46152c;
            default:
                return super.g(obj, obj2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3550e(int i10, I7 i72) {
        super(i10);
        this.f46154h = i72;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3550e(C3689h c3689h) {
        super(25);
        this.f46154h = c3689h;
    }
}
