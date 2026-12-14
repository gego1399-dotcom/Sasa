package T0;

import android.os.Bundle;
import gl.InterfaceC3432T;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import q0.C4624g;

/* renamed from: T0.x0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C0937x0 implements m4.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15492a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f15493b;

    public /* synthetic */ C0937x0(int i10, Object obj) {
        this.f15492a = i10;
        this.f15493b = obj;
    }

    @Override // m4.c
    public final Bundle a() {
        Pair[] pairArr;
        switch (this.f15492a) {
            case 0:
                Map e10 = ((C4624g) this.f15493b).e();
                Bundle bundle = new Bundle();
                for (Map.Entry entry : e10.entrySet()) {
                    String str = (String) entry.getKey();
                    List list = (List) entry.getValue();
                    bundle.putParcelableArrayList(str, list instanceof ArrayList ? (ArrayList) list : new ArrayList<>(list));
                }
                return bundle;
            default:
                Km.f fVar = (Km.f) this.f15493b;
                for (Map.Entry entry2 : kotlin.collections.y.y((LinkedHashMap) fVar.f9363e).entrySet()) {
                    fVar.K((String) entry2.getKey(), ((gl.l0) ((InterfaceC3432T) entry2.getValue())).getValue());
                }
                for (Map.Entry entry3 : kotlin.collections.y.y((LinkedHashMap) fVar.f9361c).entrySet()) {
                    fVar.K((String) entry3.getKey(), ((m4.c) entry3.getValue()).a());
                }
                LinkedHashMap linkedHashMap = (LinkedHashMap) fVar.f9360b;
                if (linkedHashMap.isEmpty()) {
                    pairArr = new Pair[0];
                } else {
                    ArrayList arrayList = new ArrayList(linkedHashMap.size());
                    for (Map.Entry entry4 : linkedHashMap.entrySet()) {
                        arrayList.add(new Pair((String) entry4.getKey(), entry4.getValue()));
                    }
                    pairArr = (Pair[]) arrayList.toArray(new Pair[0]);
                }
                return A2.k.f((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
        }
    }
}
