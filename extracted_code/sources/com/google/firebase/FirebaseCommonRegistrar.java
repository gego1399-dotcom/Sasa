package com.google.firebase;

import D3.d;
import Id.a;
import Id.b;
import Id.j;
import Id.t;
import android.content.Context;
import android.os.Build;
import androidx.room.I;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.messaging.p;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.i;
import xe.C5199c;
import xe.C5200d;
import xe.InterfaceC5201e;
import xe.f;

/* loaded from: classes.dex */
public class FirebaseCommonRegistrar implements ComponentRegistrar {
    public static String a(String str) {
        return str.replace(' ', '_').replace('/', '_');
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        String str;
        ArrayList arrayList = new ArrayList();
        a b7 = b.b(Fe.b.class);
        b7.a(new j(2, 0, Fe.a.class));
        b7.f7875g = new d(5);
        arrayList.add(b7.b());
        t tVar = new t(Gd.a.class, Executor.class);
        a aVar = new a(C5199c.class, new Class[]{InterfaceC5201e.class, f.class});
        aVar.a(j.b(Context.class));
        aVar.a(j.b(FirebaseApp.class));
        aVar.a(new j(2, 0, C5200d.class));
        aVar.a(new j(1, 1, Fe.b.class));
        aVar.a(new j(tVar, 1, 0));
        aVar.f7875g = new p(tVar, 1);
        arrayList.add(aVar.b());
        arrayList.add(I.Z("fire-android", String.valueOf(Build.VERSION.SDK_INT)));
        arrayList.add(I.Z("fire-core", "22.0.1"));
        arrayList.add(I.Z("device-name", a(Build.PRODUCT)));
        arrayList.add(I.Z("device-model", a(Build.DEVICE)));
        arrayList.add(I.Z("device-brand", a(Build.BRAND)));
        arrayList.add(I.c1("android-target-sdk", new d(1)));
        arrayList.add(I.c1("android-min-sdk", new d(2)));
        arrayList.add(I.c1("android-platform", new d(3)));
        arrayList.add(I.c1("android-installer", new d(4)));
        try {
            str = i.f50862e.toString();
        } catch (NoClassDefFoundError unused) {
            str = null;
        }
        if (str != null) {
            arrayList.add(I.Z("kotlin", str));
        }
        return arrayList;
    }
}
