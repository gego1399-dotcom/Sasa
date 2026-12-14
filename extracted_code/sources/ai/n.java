package ai;

import Ak.M;
import Rj.InterfaceC0848d;
import com.checkout.address.model.validation.contract.AddressValidator;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import t2.C4846d;
import t2.C4848f;

/* loaded from: classes4.dex */
public final class n implements AddressValidator {

    /* renamed from: a, reason: collision with root package name */
    public LinkedHashMap f19976a;

    public n(Yd.b snapshot) {
        Intrinsics.d(snapshot, "snapshot");
        this.f19976a = new LinkedHashMap();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("key", snapshot.f18717b.X());
        le.l lVar = snapshot.f18716a;
        linkedHashMap.put(AppMeasurementSdk.ConditionalUserProperty.VALUE, lVar.f51406a.getValue());
        Object value = lVar.f51406a.j0().getValue();
        linkedHashMap.put(RemoteMessageConst.Notification.PRIORITY, value instanceof Long ? Double.valueOf(((Long) value).longValue()) : value);
        if (r3 == 0) {
            linkedHashMap.put("childKeys", CollectionsKt.emptyList());
        } else {
            String[] strArr = new String[r3];
            int i10 = 0;
            for (int i11 = 0; i11 < r3; i11++) {
                strArr[i11] = "";
            }
            M m = new M(7, new Yd.a(0, snapshot, lVar.iterator()));
            while (m.hasNext()) {
                String X10 = ((Yd.b) m.next()).f18717b.X();
                if (X10 == null) {
                    X10 = "";
                }
                strArr[i10] = X10;
                i10++;
            }
            linkedHashMap.put("childKeys", ArraysKt.k0(strArr));
        }
        this.f19976a.put("snapshot", linkedHashMap);
    }

    public void a(InterfaceC0848d clazz, Function1 initializer) {
        Intrinsics.d(clazz, "clazz");
        Intrinsics.d(initializer, "initializer");
        LinkedHashMap linkedHashMap = this.f19976a;
        if (!linkedHashMap.containsKey(clazz)) {
            linkedHashMap.put(clazz, new C4848f(clazz, initializer));
            return;
        }
        throw new IllegalArgumentException(("A `initializer` with the same `clazz` has already been added: " + clazz.u() + '.').toString());
    }

    public C4846d b() {
        Collection initializers = this.f19976a.values();
        Intrinsics.d(initializers, "initializers");
        C4848f[] c4848fArr = (C4848f[]) initializers.toArray(new C4848f[0]);
        return new C4846d((C4848f[]) Arrays.copyOf(c4848fArr, c4848fArr.length));
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x008a  */
    @Override // com.checkout.address.model.validation.contract.AddressValidator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public N8.c validateField(com.checkout.components.interfaces.model.AddressField r11, java.lang.String r12) {
        /*
            Method dump skipped, instructions count: 218
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ai.n.validateField(com.checkout.components.interfaces.model.AddressField, java.lang.String):N8.c");
    }

    public n(int i10) {
        switch (i10) {
            case 4:
                this.f19976a = new LinkedHashMap();
                break;
            default:
                this.f19976a = new LinkedHashMap();
                break;
        }
    }
}
