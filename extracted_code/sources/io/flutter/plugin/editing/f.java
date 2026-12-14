package io.flutter.plugin.editing;

import Rh.I;
import android.text.Selection;
import android.text.SpannableStringBuilder;
import android.util.Log;
import android.view.View;
import android.view.inputmethod.BaseInputConnection;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class f extends SpannableStringBuilder {

    /* renamed from: a, reason: collision with root package name */
    public int f47363a = 0;

    /* renamed from: b, reason: collision with root package name */
    public int f47364b = 0;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f47365c = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f47366d = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f47367e = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    public String f47368f;

    /* renamed from: g, reason: collision with root package name */
    public String f47369g;

    /* renamed from: h, reason: collision with root package name */
    public int f47370h;

    /* renamed from: i, reason: collision with root package name */
    public int f47371i;

    /* renamed from: j, reason: collision with root package name */
    public int f47372j;

    /* renamed from: k, reason: collision with root package name */
    public int f47373k;

    /* renamed from: l, reason: collision with root package name */
    public final d f47374l;

    public f(I i10, View view) {
        this.f47374l = new d(view, this);
        if (i10 != null) {
            f(i10);
        }
    }

    public final void a(e eVar) {
        if (this.f47364b > 0) {
            Log.e("ListenableEditingState", "adding a listener " + eVar.toString() + " in a listener callback");
        }
        if (this.f47363a <= 0) {
            this.f47365c.add(eVar);
        } else {
            Log.w("ListenableEditingState", "a listener was added to EditingState while a batch edit was in progress");
            this.f47366d.add(eVar);
        }
    }

    public final void b() {
        this.f47363a++;
        if (this.f47364b > 0) {
            Log.e("ListenableEditingState", "editing state should not be changed in a listener callback");
        }
        if (this.f47363a != 1 || this.f47365c.isEmpty()) {
            return;
        }
        this.f47369g = toString();
        this.f47370h = Selection.getSelectionStart(this);
        this.f47371i = Selection.getSelectionEnd(this);
        this.f47372j = BaseInputConnection.getComposingSpanStart(this);
        this.f47373k = BaseInputConnection.getComposingSpanEnd(this);
    }

    public final void c() {
        int i10 = this.f47363a;
        if (i10 == 0) {
            Log.e("ListenableEditingState", "endBatchEdit called without a matching beginBatchEdit");
            return;
        }
        ArrayList arrayList = this.f47365c;
        ArrayList arrayList2 = this.f47366d;
        if (i10 == 1) {
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                e eVar = (e) it.next();
                this.f47364b++;
                eVar.a(true);
                this.f47364b--;
            }
            if (!arrayList.isEmpty()) {
                arrayList.size();
                d(!toString().equals(this.f47369g), (this.f47370h == Selection.getSelectionStart(this) && this.f47371i == Selection.getSelectionEnd(this)) ? false : true, (this.f47372j == BaseInputConnection.getComposingSpanStart(this) && this.f47373k == BaseInputConnection.getComposingSpanEnd(this)) ? false : true);
            }
        }
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        this.f47363a--;
    }

    public final void d(boolean z5, boolean z6, boolean z10) {
        if (z5 || z6 || z10) {
            Iterator it = this.f47365c.iterator();
            while (it.hasNext()) {
                e eVar = (e) it.next();
                this.f47364b++;
                eVar.a(z5);
                this.f47364b--;
            }
        }
    }

    public final void e(e eVar) {
        if (this.f47364b > 0) {
            Log.e("ListenableEditingState", "removing a listener " + eVar.toString() + " in a listener callback");
        }
        this.f47365c.remove(eVar);
        if (this.f47363a > 0) {
            this.f47366d.remove(eVar);
        }
    }

    public final void f(I i10) {
        b();
        replace(0, length(), (CharSequence) i10.f14485a);
        if (i10.c()) {
            Selection.setSelection(this, i10.f14486b, i10.f14487c);
        } else {
            Selection.removeSelection(this);
        }
        int i11 = i10.f14488d;
        int i12 = i10.f14489e;
        if (i11 < 0 || i11 >= i12) {
            BaseInputConnection.removeComposingSpans(this);
        } else {
            this.f47374l.setComposingRegion(i11, i12);
        }
        this.f47367e.clear();
        c();
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spannable
    public final void setSpan(Object obj, int i10, int i11, int i12) {
        super.setSpan(obj, i10, i11, i12);
        this.f47367e.add(new i(toString(), Selection.getSelectionStart(this), Selection.getSelectionEnd(this), BaseInputConnection.getComposingSpanStart(this), BaseInputConnection.getComposingSpanEnd(this)));
    }

    @Override // android.text.SpannableStringBuilder, java.lang.CharSequence
    public final String toString() {
        String str = this.f47368f;
        if (str != null) {
            return str;
        }
        String spannableStringBuilder = super.toString();
        this.f47368f = spannableStringBuilder;
        return spannableStringBuilder;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final SpannableStringBuilder replace(int i10, int i11, CharSequence charSequence, int i12, int i13) {
        if (this.f47364b > 0) {
            Log.e("ListenableEditingState", "editing state should not be changed in a listener callback");
        }
        String fVar = toString();
        int i14 = i11 - i10;
        boolean z5 = i14 != i13 - i12;
        for (int i15 = 0; i15 < i14 && !z5; i15++) {
            z5 |= charAt(i10 + i15) != charSequence.charAt(i12 + i15);
        }
        if (z5) {
            this.f47368f = null;
        }
        int selectionStart = Selection.getSelectionStart(this);
        int selectionEnd = Selection.getSelectionEnd(this);
        int composingSpanStart = BaseInputConnection.getComposingSpanStart(this);
        int composingSpanEnd = BaseInputConnection.getComposingSpanEnd(this);
        SpannableStringBuilder replace = super.replace(i10, i11, charSequence, i12, i13);
        this.f47367e.add(new i(fVar, i10, i11, charSequence, Selection.getSelectionStart(this), Selection.getSelectionEnd(this), BaseInputConnection.getComposingSpanStart(this), BaseInputConnection.getComposingSpanEnd(this)));
        if (this.f47363a > 0) {
            return replace;
        }
        d(z5, (Selection.getSelectionStart(this) == selectionStart && Selection.getSelectionEnd(this) == selectionEnd) ? false : true, (BaseInputConnection.getComposingSpanStart(this) == composingSpanStart && BaseInputConnection.getComposingSpanEnd(this) == composingSpanEnd) ? false : true);
        return replace;
    }
}
