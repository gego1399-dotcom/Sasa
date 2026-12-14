package d0;

import android.content.Context;
import android.view.ViewGroup;
import com.google.android.recaptcha.internal.I7;
import com.talabat.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.collections.CollectionsKt;

/* renamed from: d0.g, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2822g extends ViewGroup {

    /* renamed from: a, reason: collision with root package name */
    public final int f41560a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f41561b;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f41562c;

    /* renamed from: d, reason: collision with root package name */
    public final I7 f41563d;

    /* renamed from: e, reason: collision with root package name */
    public int f41564e;

    public C2822g(Context context) {
        super(context);
        this.f41560a = 5;
        ArrayList arrayList = new ArrayList();
        this.f41561b = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.f41562c = arrayList2;
        this.f41563d = new I7(1);
        setClipChildren(false);
        C2824i c2824i = new C2824i(context);
        addView(c2824i);
        arrayList.add(c2824i);
        arrayList2.add(c2824i);
        this.f41564e = 1;
        setTag(R.id.hide_in_inspector_tag, Boolean.TRUE);
    }

    public final C2824i a(InterfaceC2823h interfaceC2823h) {
        I7 i72 = this.f41563d;
        LinkedHashMap linkedHashMap = (LinkedHashMap) i72.f31782a;
        LinkedHashMap linkedHashMap2 = (LinkedHashMap) i72.f31782a;
        LinkedHashMap linkedHashMap3 = (LinkedHashMap) i72.f31783b;
        C2824i c2824i = (C2824i) linkedHashMap.get(interfaceC2823h);
        if (c2824i != null) {
            return c2824i;
        }
        C2824i c2824i2 = (C2824i) CollectionsKt.l0(this.f41562c);
        if (c2824i2 == null) {
            int i10 = this.f41564e;
            ArrayList arrayList = this.f41561b;
            if (i10 > CollectionsKt.O(arrayList)) {
                c2824i2 = new C2824i(getContext());
                addView(c2824i2);
                arrayList.add(c2824i2);
            } else {
                c2824i2 = (C2824i) arrayList.get(this.f41564e);
                InterfaceC2823h interfaceC2823h2 = (InterfaceC2823h) linkedHashMap3.get(c2824i2);
                if (interfaceC2823h2 != null) {
                    interfaceC2823h2.Y();
                    C2824i c2824i3 = (C2824i) linkedHashMap2.get(interfaceC2823h2);
                    if (c2824i3 != null) {
                    }
                    linkedHashMap2.remove(interfaceC2823h2);
                    c2824i2.c();
                }
            }
            int i11 = this.f41564e;
            if (i11 < this.f41560a - 1) {
                this.f41564e = i11 + 1;
            } else {
                this.f41564e = 0;
            }
        }
        linkedHashMap2.put(interfaceC2823h, c2824i2);
        linkedHashMap3.put(c2824i2, interfaceC2823h);
        return c2824i2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z5, int i10, int i11, int i12, int i13) {
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        setMeasuredDimension(0, 0);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
    }
}
