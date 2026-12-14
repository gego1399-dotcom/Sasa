package Wc;

import R1.W;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import java.util.WeakHashMap;

/* loaded from: classes3.dex */
public final class s extends ArrayAdapter {

    /* renamed from: a, reason: collision with root package name */
    public ColorStateList f17948a;

    /* renamed from: b, reason: collision with root package name */
    public ColorStateList f17949b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ t f17950c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(t tVar, Context context, int i10, String[] strArr) {
        super(context, i10, strArr);
        this.f17950c = tVar;
        a();
    }

    public final void a() {
        ColorStateList colorStateList;
        t tVar = this.f17950c;
        ColorStateList colorStateList2 = tVar.f17958l;
        ColorStateList colorStateList3 = null;
        if (colorStateList2 != null) {
            int[] iArr = {R.attr.state_pressed};
            colorStateList = new ColorStateList(new int[][]{iArr, new int[0]}, new int[]{colorStateList2.getColorForState(iArr, 0), 0});
        } else {
            colorStateList = null;
        }
        this.f17949b = colorStateList;
        if (tVar.f17957k != 0 && tVar.f17958l != null) {
            int[] iArr2 = {R.attr.state_hovered, -16842919};
            int[] iArr3 = {R.attr.state_selected, -16842919};
            colorStateList3 = new ColorStateList(new int[][]{iArr3, iArr2, new int[0]}, new int[]{I1.a.b(tVar.f17958l.getColorForState(iArr3, 0), tVar.f17957k), I1.a.b(tVar.f17958l.getColorForState(iArr2, 0), tVar.f17957k), tVar.f17957k});
        }
        this.f17948a = colorStateList3;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final View getView(int i10, View view, ViewGroup viewGroup) {
        View view2 = super.getView(i10, view, viewGroup);
        if (view2 instanceof TextView) {
            TextView textView = (TextView) view2;
            t tVar = this.f17950c;
            Drawable drawable = null;
            if (tVar.getText().toString().contentEquals(textView.getText()) && tVar.f17957k != 0) {
                ColorDrawable colorDrawable = new ColorDrawable(tVar.f17957k);
                if (this.f17949b != null) {
                    colorDrawable.setTintList(this.f17948a);
                    drawable = new RippleDrawable(this.f17949b, colorDrawable, null);
                } else {
                    drawable = colorDrawable;
                }
            }
            WeakHashMap weakHashMap = W.f13115a;
            textView.setBackground(drawable);
        }
        return view2;
    }
}
