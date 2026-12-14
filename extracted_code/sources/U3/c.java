package U3;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes3.dex */
public final class c extends View implements j {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f16016a;

    /* renamed from: b, reason: collision with root package name */
    public List f16017b;

    /* renamed from: c, reason: collision with root package name */
    public float f16018c;

    /* renamed from: d, reason: collision with root package name */
    public d f16019d;

    /* renamed from: e, reason: collision with root package name */
    public float f16020e;

    public c(Context context, int i10) {
        super(context, null);
        this.f16016a = new ArrayList();
        this.f16017b = Collections.EMPTY_LIST;
        this.f16018c = 0.0533f;
        this.f16019d = d.f16021g;
        this.f16020e = 0.08f;
    }

    @Override // U3.j
    public final void a(List list, d dVar, float f6, float f10) {
        this.f16017b = list;
        this.f16019d = dVar;
        this.f16018c = f6;
        this.f16020e = f10;
        while (true) {
            ArrayList arrayList = this.f16016a;
            if (arrayList.size() >= list.size()) {
                invalidate();
                return;
            }
            arrayList.add(new i(getContext()));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:126:0x059d  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x05fc  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x05ff  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0395  */
    /* JADX WARN: Type inference failed for: r12v21, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r12v4, types: [java.lang.CharSequence, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v8, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r14v3, types: [java.lang.CharSequence, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v19, types: [gd.r] */
    /* JADX WARN: Type inference failed for: r7v6, types: [gd.r] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void dispatchDraw(android.graphics.Canvas r48) {
        /*
            Method dump skipped, instructions count: 1580
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: U3.c.dispatchDraw(android.graphics.Canvas):void");
    }
}
