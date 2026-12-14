package androidx.media3.ui;

import Dc.h;
import I6.x;
import U3.k;
import U3.l;
import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.CheckedTextView;
import android.widget.LinearLayout;
import androidx.media3.common.b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import z2.E;
import z2.S;
import z2.T;
import z2.X;

/* loaded from: classes3.dex */
public class TrackSelectionView extends LinearLayout {

    /* renamed from: a, reason: collision with root package name */
    public final int f21883a;

    /* renamed from: b, reason: collision with root package name */
    public final LayoutInflater f21884b;

    /* renamed from: c, reason: collision with root package name */
    public final CheckedTextView f21885c;

    /* renamed from: d, reason: collision with root package name */
    public final CheckedTextView f21886d;

    /* renamed from: e, reason: collision with root package name */
    public final h f21887e;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f21888f;

    /* renamed from: g, reason: collision with root package name */
    public final HashMap f21889g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f21890h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f21891i;

    /* renamed from: j, reason: collision with root package name */
    public k f21892j;

    /* renamed from: k, reason: collision with root package name */
    public CheckedTextView[][] f21893k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f21894l;

    public TrackSelectionView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        setOrientation(1);
        setSaveFromParentEnabled(false);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{R.attr.selectableItemBackground});
        int resourceId = obtainStyledAttributes.getResourceId(0, 0);
        this.f21883a = resourceId;
        obtainStyledAttributes.recycle();
        LayoutInflater from = LayoutInflater.from(context);
        this.f21884b = from;
        h hVar = new h(2, this);
        this.f21887e = hVar;
        this.f21892j = new x(getResources());
        this.f21888f = new ArrayList();
        this.f21889g = new HashMap();
        CheckedTextView checkedTextView = (CheckedTextView) from.inflate(R.layout.simple_list_item_single_choice, (ViewGroup) this, false);
        this.f21885c = checkedTextView;
        checkedTextView.setBackgroundResource(resourceId);
        checkedTextView.setText(com.talabat.R.string.exo_track_selection_none);
        checkedTextView.setEnabled(false);
        checkedTextView.setFocusable(true);
        checkedTextView.setOnClickListener(hVar);
        checkedTextView.setVisibility(8);
        addView(checkedTextView);
        addView(from.inflate(com.talabat.R.layout.exo_list_divider, (ViewGroup) this, false));
        CheckedTextView checkedTextView2 = (CheckedTextView) from.inflate(R.layout.simple_list_item_single_choice, (ViewGroup) this, false);
        this.f21886d = checkedTextView2;
        checkedTextView2.setBackgroundResource(resourceId);
        checkedTextView2.setText(com.talabat.R.string.exo_track_selection_auto);
        checkedTextView2.setEnabled(false);
        checkedTextView2.setFocusable(true);
        checkedTextView2.setOnClickListener(hVar);
        addView(checkedTextView2);
    }

    public final void a() {
        this.f21885c.setChecked(this.f21894l);
        boolean z5 = this.f21894l;
        HashMap hashMap = this.f21889g;
        this.f21886d.setChecked(!z5 && hashMap.isEmpty());
        for (int i10 = 0; i10 < this.f21893k.length; i10++) {
            T t9 = (T) hashMap.get(((X) this.f21888f.get(i10)).f58856b);
            int i11 = 0;
            while (true) {
                CheckedTextView[] checkedTextViewArr = this.f21893k[i10];
                if (i11 < checkedTextViewArr.length) {
                    if (t9 != null) {
                        Object tag = checkedTextViewArr[i11].getTag();
                        tag.getClass();
                        this.f21893k[i10][i11].setChecked(t9.f58813b.contains(Integer.valueOf(((l) tag).f16072b)));
                    } else {
                        checkedTextViewArr[i11].setChecked(false);
                    }
                    i11++;
                }
            }
        }
    }

    public final void b() {
        String a2;
        boolean z5;
        boolean z6;
        boolean z10 = true;
        for (int childCount = getChildCount() - 1; childCount >= 3; childCount--) {
            removeViewAt(childCount);
        }
        ArrayList arrayList = this.f21888f;
        boolean isEmpty = arrayList.isEmpty();
        CheckedTextView checkedTextView = this.f21886d;
        CheckedTextView checkedTextView2 = this.f21885c;
        boolean z11 = false;
        if (isEmpty) {
            checkedTextView2.setEnabled(false);
            checkedTextView.setEnabled(false);
            return;
        }
        checkedTextView2.setEnabled(true);
        checkedTextView.setEnabled(true);
        this.f21893k = new CheckedTextView[arrayList.size()][];
        int i10 = 0;
        boolean z12 = this.f21891i && arrayList.size() > 1;
        while (i10 < arrayList.size()) {
            X x10 = (X) arrayList.get(i10);
            boolean z13 = (this.f21890h && x10.f58857c) ? z10 : z11 ? 1 : 0;
            CheckedTextView[][] checkedTextViewArr = this.f21893k;
            int i11 = x10.f58855a;
            checkedTextViewArr[i10] = new CheckedTextView[i11];
            l[] lVarArr = new l[i11];
            for (int i12 = z11 ? 1 : 0; i12 < x10.f58855a; i12++) {
                lVarArr[i12] = new l(x10, i12);
            }
            int i13 = z11 ? 1 : 0;
            boolean z14 = z12;
            while (i13 < i11) {
                LayoutInflater layoutInflater = this.f21884b;
                if (i13 == 0) {
                    addView(layoutInflater.inflate(com.talabat.R.layout.exo_list_divider, this, z11));
                }
                CheckedTextView checkedTextView3 = (CheckedTextView) layoutInflater.inflate((z13 || z14) ? R.layout.simple_list_item_multiple_choice : R.layout.simple_list_item_single_choice, this, z11);
                checkedTextView3.setBackgroundResource(this.f21883a);
                k kVar = this.f21892j;
                l lVar = lVarArr[i13];
                b b7 = lVar.f16071a.b(lVar.f16072b);
                x xVar = (x) kVar;
                Resources resources = xVar.f7574b;
                Resources resources2 = xVar.f7574b;
                String str = b7.n;
                int i14 = b7.f21806j;
                ArrayList arrayList2 = arrayList;
                int i15 = b7.f21786F;
                boolean z15 = z14;
                int i16 = b7.f21815v;
                int i17 = i10;
                int i18 = b7.u;
                String str2 = b7.f21807k;
                int i19 = E.i(str);
                boolean z16 = z13;
                l[] lVarArr2 = lVarArr;
                if (i19 == -1) {
                    if (E.j(str2) == null) {
                        if (E.b(str2) == null) {
                            if (i18 == -1 && i16 == -1) {
                                if (i15 == -1 && b7.f21787G == -1) {
                                    i19 = -1;
                                }
                            }
                        }
                        i19 = 1;
                    }
                    i19 = 2;
                }
                if (i19 == 2) {
                    a2 = xVar.c(xVar.b(b7), (i18 == -1 || i16 == -1) ? "" : resources.getString(com.talabat.R.string.exo_track_resolution, Integer.valueOf(i18), Integer.valueOf(i16)), i14 != -1 ? resources2.getString(com.talabat.R.string.exo_track_bitrate, Float.valueOf(i14 / 1000000.0f)) : "");
                } else if (i19 == 1) {
                    a2 = xVar.c(xVar.a(b7), (i15 == -1 || i15 < 1) ? "" : i15 != 1 ? i15 != 2 ? (i15 == 6 || i15 == 7) ? resources.getString(com.talabat.R.string.exo_track_surround_5_point_1) : i15 != 8 ? resources.getString(com.talabat.R.string.exo_track_surround) : resources.getString(com.talabat.R.string.exo_track_surround_7_point_1) : resources.getString(com.talabat.R.string.exo_track_stereo) : resources.getString(com.talabat.R.string.exo_track_mono), i14 != -1 ? resources2.getString(com.talabat.R.string.exo_track_bitrate, Float.valueOf(i14 / 1000000.0f)) : "");
                } else {
                    a2 = xVar.a(b7);
                }
                if (a2.isEmpty()) {
                    String str3 = b7.f21800d;
                    a2 = (str3 == null || str3.trim().isEmpty()) ? resources.getString(com.talabat.R.string.exo_track_unknown) : resources.getString(com.talabat.R.string.exo_track_unknown_name, str3);
                }
                checkedTextView3.setText(a2);
                checkedTextView3.setTag(lVarArr2[i13]);
                if (x10.f58858d[i13] != 4) {
                    z5 = false;
                    checkedTextView3.setFocusable(false);
                    checkedTextView3.setEnabled(false);
                    z6 = true;
                } else {
                    z5 = false;
                    z6 = true;
                    checkedTextView3.setFocusable(true);
                    checkedTextView3.setOnClickListener(this.f21887e);
                }
                this.f21893k[i17][i13] = checkedTextView3;
                addView(checkedTextView3);
                i13++;
                z11 = z5;
                z10 = z6;
                arrayList = arrayList2;
                z14 = z15;
                i10 = i17;
                z13 = z16;
                lVarArr = lVarArr2;
            }
            boolean z17 = z11 ? 1 : 0;
            i10++;
            arrayList = arrayList;
            z12 = z14;
        }
        a();
    }

    public boolean getIsDisabled() {
        return this.f21894l;
    }

    public Map<S, T> getOverrides() {
        return this.f21889g;
    }

    public void setAllowAdaptiveSelections(boolean z5) {
        if (this.f21890h != z5) {
            this.f21890h = z5;
            b();
        }
    }

    public void setAllowMultipleOverrides(boolean z5) {
        if (this.f21891i != z5) {
            this.f21891i = z5;
            if (!z5) {
                HashMap hashMap = this.f21889g;
                if (hashMap.size() > 1) {
                    HashMap hashMap2 = new HashMap();
                    int i10 = 0;
                    while (true) {
                        ArrayList arrayList = this.f21888f;
                        if (i10 >= arrayList.size()) {
                            break;
                        }
                        T t9 = (T) hashMap.get(((X) arrayList.get(i10)).f58856b);
                        if (t9 != null && hashMap2.isEmpty()) {
                            hashMap2.put(t9.f58812a, t9);
                        }
                        i10++;
                    }
                    hashMap.clear();
                    hashMap.putAll(hashMap2);
                }
            }
            b();
        }
    }

    public void setShowDisableOption(boolean z5) {
        this.f21885c.setVisibility(z5 ? 0 : 8);
    }

    public void setTrackNameProvider(k kVar) {
        kVar.getClass();
        this.f21892j = kVar;
        b();
    }
}
