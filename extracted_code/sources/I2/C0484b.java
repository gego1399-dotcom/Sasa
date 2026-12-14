package I2;

import Na.C0607c;
import android.content.Context;
import java.util.HashMap;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import za.C5410b;

/* renamed from: I2.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0484b implements io.flutter.plugin.platform.j {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f7155a;

    public C0484b(int i10) {
        switch (i10) {
            case 1:
                this.f7155a = new HashMap();
                break;
            case 2:
                this.f7155a = new HashMap();
                break;
            default:
                this.f7155a = new HashMap();
                break;
        }
    }

    public synchronized za.p a(C5410b accessTokenAppIdPair) {
        Intrinsics.d(accessTokenAppIdPair, "accessTokenAppIdPair");
        return (za.p) this.f7155a.get(accessTokenAppIdPair);
    }

    public synchronized za.p b(C5410b c5410b) {
        Context a2;
        C0607c g12;
        za.p pVar = (za.p) this.f7155a.get(c5410b);
        if (pVar == null && (g12 = androidx.room.I.g1((a2 = ya.o.a()))) != null) {
            pVar = new za.p(g12, A2.k.s(a2));
        }
        if (pVar == null) {
            return null;
        }
        this.f7155a.put(c5410b, pVar);
        return pVar;
    }

    public synchronized Set c() {
        Set keySet;
        keySet = this.f7155a.keySet();
        Intrinsics.c(keySet, "stateMap.keys");
        return keySet;
    }

    public boolean d(String str, io.flutter.plugin.platform.i iVar) {
        HashMap hashMap = this.f7155a;
        if (hashMap.containsKey(str)) {
            return false;
        }
        hashMap.put(str, iVar);
        return true;
    }
}
