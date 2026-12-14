package com.fingerprintjs.android.fpjs_pro_internal;

import java.net.NetworkInterface;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "Lcom/fingerprintjs/android/fpjs_pro_internal/w3;", "b", "()Ljava/util/List;"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes3.dex */
final class v3 extends Lambda implements Function0<List<? extends w3>> {

    /* renamed from: c, reason: collision with root package name */
    public static int f28489c = 0;

    /* renamed from: d, reason: collision with root package name */
    public static int f28490d = 1;

    public final List<w3> b() {
        N14263A23323 settopp6481;
        Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
        Intrinsics.checkNotNull(networkInterfaces);
        ArrayList H4 = CollectionsKt.H(Collections.list(networkInterfaces));
        ArrayList arrayList = new ArrayList();
        Iterator it = H4.iterator();
        f28489c = (f28490d + 33) % 128;
        while (it.hasNext()) {
            NetworkInterface networkInterface = (NetworkInterface) it.next();
            try {
                String name = networkInterface.getName();
                Intrinsics.checkNotNull(name);
                settopp6481 = new component8(new w3(name, networkInterface.isUp()));
                int i10 = f28490d;
                f28489c = ((i10 ^ 95) + ((i10 & 95) << 1)) % 128;
            } catch (Throwable th2) {
                settopp6481 = new setTopP6481(th2);
            }
            w3 w3Var = (w3) component13.vD14832N6715(settopp6481, null);
            if (w3Var != null) {
                int i11 = f28490d;
                int i12 = (i11 ^ 81) + ((i11 & 81) << 1);
                f28489c = i12 % 128;
                if (i12 % 2 != 0) {
                    arrayList.add(w3Var);
                    throw null;
                }
                arrayList.add(w3Var);
            }
        }
        return arrayList;
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* synthetic */ List<? extends w3> invoke() {
        f28490d = (f28489c + 33) % 128;
        List<w3> b7 = b();
        int i10 = f28489c + 77;
        f28490d = i10 % 128;
        if (i10 % 2 != 0) {
            return b7;
        }
        throw null;
    }
}
