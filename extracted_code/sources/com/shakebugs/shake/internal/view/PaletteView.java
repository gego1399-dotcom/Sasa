package com.shakebugs.shake.internal.view;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.shakebugs.shake.R;
import com.shakebugs.shake.internal.n5;
import com.shakebugs.shake.internal.ua;
import com.shakebugs.shake.internal.ui.base.view.ShakeIconView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes4.dex */
public class PaletteView extends LinearLayout {

    /* renamed from: a, reason: collision with root package name */
    private final int f41323a;

    /* renamed from: b, reason: collision with root package name */
    private final int f41324b;

    /* renamed from: c, reason: collision with root package name */
    private List f41325c;

    /* renamed from: d, reason: collision with root package name */
    private List f41326d;

    /* renamed from: e, reason: collision with root package name */
    private ImageView f41327e;

    /* renamed from: f, reason: collision with root package name */
    private int f41328f;

    /* renamed from: g, reason: collision with root package name */
    private i f41329g;

    /* renamed from: h, reason: collision with root package name */
    private Animator f41330h;

    /* renamed from: i, reason: collision with root package name */
    private Animator f41331i;

    /* renamed from: j, reason: collision with root package name */
    private Animator f41332j;

    public interface i {
        void a(int i10, int i11);

        void a(boolean z5);
    }

    public PaletteView(Context context) {
        super(context);
        this.f41323a = (int) ua.a(getContext(), 20.0f);
        this.f41324b = (int) ua.a(getContext(), 56.0f);
        e();
    }

    private void g() {
        removeAllViews();
        this.f41326d.clear();
        for (int i10 = 0; i10 < this.f41325c.size(); i10++) {
            n5 n5Var = new n5(getContext());
            n5Var.setLayoutParams(new LinearLayout.LayoutParams(-1, -1, 1.0f));
            n5Var.setColor(((Integer) this.f41325c.get(i10)).intValue());
            n5Var.setOnClickListener(a(i10));
            addView(n5Var);
            this.f41326d.add(n5Var);
        }
        int i11 = this.f41323a;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i11, i11);
        layoutParams.addRule(13, -1);
        ShakeIconView shakeIconView = new ShakeIconView(getContext());
        this.f41327e = shakeIconView;
        shakeIconView.setLayoutParams(layoutParams);
        this.f41327e.setImageResource(R.drawable.shake_sdk_ic_x);
        this.f41327e.setOnClickListener(new e(this));
        this.f41330h = a();
        this.f41331i = b();
        RelativeLayout relativeLayout = new RelativeLayout(getContext());
        relativeLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -1, 1.0f));
        relativeLayout.addView(this.f41327e);
        addView(relativeLayout);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        int size = this.f41325c.size() + 1;
        setPadding((getWidth() / size) / 2, 0, (getWidth() / size) / 2, 0);
    }

    public List<Integer> getPaletteColor() {
        return this.f41325c;
    }

    public i getPaletteListener() {
        return this.f41329g;
    }

    public int getSelectedIndex() {
        return this.f41328f;
    }

    public void setPaletteColors(int[] iArr) {
        setPaletteColors((List<Integer>) a(iArr));
    }

    public void setPaletteListener(i iVar) {
        this.f41329g = iVar;
    }

    public void setSelectedIndex(int i10) {
        int i11 = this.f41328f;
        if (i11 > -1) {
            ((n5) this.f41326d.get(i11)).d();
        }
        ((n5) this.f41326d.get(i10)).g();
        this.f41328f = i10;
        i iVar = this.f41329g;
        if (iVar != null) {
            iVar.a(i10, ((Integer) this.f41325c.get(i10)).intValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        Iterator it = this.f41326d.iterator();
        while (it.hasNext()) {
            ((n5) it.next()).e();
        }
    }

    private void e() {
        this.f41325c = new ArrayList();
        this.f41326d = new ArrayList();
        this.f41328f = -1;
        getViewTreeObserver().addOnGlobalLayoutListener(new d(this));
    }

    public void c() {
        if (this.f41330h.isRunning()) {
            return;
        }
        this.f41330h.start();
    }

    public void f() {
        if (this.f41331i.isRunning()) {
            return;
        }
        this.f41331i.start();
    }

    private Animator b() {
        ValueAnimator b7 = b(this.f41327e);
        b7.setDuration(200L);
        Animator loadAnimator = AnimatorInflater.loadAnimator(getContext(), R.animator.shake_sdk_fade_in);
        loadAnimator.setDuration(200L);
        loadAnimator.setTarget(this);
        ArrayList arrayList = new ArrayList(this.f41326d);
        Collections.reverse(arrayList);
        ArrayList arrayList2 = new ArrayList();
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            n5 n5Var = (n5) arrayList.get(i10);
            int size = (66 / this.f41325c.size()) * i10;
            Animator c2 = n5Var.c();
            long j10 = size;
            c2.setStartDelay(j10);
            long j11 = 200 - size;
            c2.setDuration(j11);
            ValueAnimator a2 = a(n5Var, this.f41324b);
            a2.setStartDelay(j10);
            a2.setDuration(j11);
            arrayList2.add(c2);
            arrayList2.add(a2);
        }
        arrayList2.add(b7);
        arrayList2.add(loadAnimator);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.addListener(new Bc.a(6, this));
        animatorSet.playTogether(arrayList2);
        return animatorSet;
    }

    public void setPaletteColors(List<Integer> list) {
        this.f41325c.clear();
        this.f41325c.addAll(list);
        g();
    }

    private List a(int[] iArr) {
        ArrayList arrayList = new ArrayList();
        for (int i10 : iArr) {
            arrayList.add(Integer.valueOf(i10));
        }
        return arrayList;
    }

    public PaletteView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f41323a = (int) ua.a(getContext(), 20.0f);
        this.f41324b = (int) ua.a(getContext(), 56.0f);
        e();
    }

    private View.OnClickListener a(int i10) {
        return new f(this, i10);
    }

    private Animator a() {
        ValueAnimator a2 = a(this.f41327e);
        a2.setDuration(200L);
        AnimatorSet animatorSet = (AnimatorSet) AnimatorInflater.loadAnimator(getContext(), R.animator.shake_sdk_fade_out);
        animatorSet.setDuration(200L);
        animatorSet.setTarget(this);
        ArrayList arrayList = new ArrayList();
        arrayList.add(a2);
        arrayList.add(animatorSet);
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playTogether(arrayList);
        animatorSet2.addListener(new g(this));
        return animatorSet2;
    }

    public PaletteView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f41323a = (int) ua.a(getContext(), 20.0f);
        this.f41324b = (int) ua.a(getContext(), 56.0f);
        e();
    }

    public PaletteView(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.f41323a = (int) ua.a(getContext(), 20.0f);
        this.f41324b = (int) ua.a(getContext(), 56.0f);
        e();
    }

    private ValueAnimator a(n5 n5Var, int i10) {
        ValueAnimator ofInt = ValueAnimator.ofInt(-i10, 0);
        ofInt.addUpdateListener(new h(n5Var, 2));
        return ofInt;
    }

    private ValueAnimator a(ImageView imageView) {
        ValueAnimator ofInt = ValueAnimator.ofInt(90, 0);
        ofInt.addUpdateListener(new h(imageView, 1));
        return ofInt;
    }

    private ValueAnimator b(ImageView imageView) {
        ValueAnimator ofInt = ValueAnimator.ofInt(0, 90);
        ofInt.addUpdateListener(new h(imageView, 0));
        return ofInt;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Animator b(int i10) {
        ArrayList arrayList = new ArrayList();
        int i11 = this.f41328f;
        if (i11 > -1) {
            arrayList.add(((n5) this.f41326d.get(i11)).a());
        }
        arrayList.add(((n5) this.f41326d.get(i10)).b());
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList);
        Animator a2 = a();
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.play(a2).after(animatorSet);
        return animatorSet2;
    }
}
