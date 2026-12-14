package com.google.android.gms.dynamic;

import Ub.a;
import Ub.b;
import Ub.c;
import android.app.Fragment;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.google.android.gms.common.internal.Preconditions;

/* loaded from: classes3.dex */
public final class FragmentWrapper extends a {

    /* renamed from: b, reason: collision with root package name */
    public final Fragment f29303b;

    public FragmentWrapper(Fragment fragment) {
        this.f29303b = fragment;
    }

    public static FragmentWrapper wrap(Fragment fragment) {
        if (fragment != null) {
            return new FragmentWrapper(fragment);
        }
        return null;
    }

    @Override // Ub.b
    public final b A() {
        return wrap(this.f29303b.getTargetFragment());
    }

    @Override // Ub.b
    public final boolean C() {
        return this.f29303b.getRetainInstance();
    }

    @Override // Ub.b
    public final int D() {
        return this.f29303b.getTargetRequestCode();
    }

    @Override // Ub.b
    public final boolean E() {
        return this.f29303b.getUserVisibleHint();
    }

    @Override // Ub.b
    public final boolean F() {
        return this.f29303b.isDetached();
    }

    @Override // Ub.b
    public final void G(c cVar) {
        View view = (View) ObjectWrapper.unwrap(cVar);
        Preconditions.checkNotNull(view);
        this.f29303b.unregisterForContextMenu(view);
    }

    @Override // Ub.b
    public final void H(boolean z5) {
        this.f29303b.setHasOptionsMenu(z5);
    }

    @Override // Ub.b
    public final void I(boolean z5) {
        this.f29303b.setMenuVisibility(z5);
    }

    @Override // Ub.b
    public final void J(c cVar) {
        View view = (View) ObjectWrapper.unwrap(cVar);
        Preconditions.checkNotNull(view);
        this.f29303b.registerForContextMenu(view);
    }

    @Override // Ub.b
    public final boolean O() {
        return this.f29303b.isAdded();
    }

    @Override // Ub.b
    public final void P(boolean z5) {
        this.f29303b.setRetainInstance(z5);
    }

    @Override // Ub.b
    public final void T(boolean z5) {
        this.f29303b.setUserVisibleHint(z5);
    }

    @Override // Ub.b
    public final boolean W() {
        return this.f29303b.isInLayout();
    }

    @Override // Ub.b
    public final b a() {
        return wrap(this.f29303b.getParentFragment());
    }

    @Override // Ub.b
    public final boolean a0() {
        return this.f29303b.isRemoving();
    }

    @Override // Ub.b
    public final Bundle c() {
        return this.f29303b.getArguments();
    }

    @Override // Ub.b
    public final c d() {
        return ObjectWrapper.wrap(this.f29303b.getActivity());
    }

    @Override // Ub.b
    public final void d0(int i10, Intent intent) {
        this.f29303b.startActivityForResult(intent, i10);
    }

    @Override // Ub.b
    public final boolean e0() {
        return this.f29303b.isResumed();
    }

    @Override // Ub.b
    public final int f() {
        return this.f29303b.getId();
    }

    @Override // Ub.b
    public final boolean i0() {
        return this.f29303b.isHidden();
    }

    @Override // Ub.b
    public final void s0(Intent intent) {
        this.f29303b.startActivity(intent);
    }

    @Override // Ub.b
    public final c w() {
        return ObjectWrapper.wrap(this.f29303b.getResources());
    }

    @Override // Ub.b
    public final String x() {
        return this.f29303b.getTag();
    }

    @Override // Ub.b
    public final boolean x0() {
        return this.f29303b.isVisible();
    }

    @Override // Ub.b
    public final c z() {
        return ObjectWrapper.wrap(this.f29303b.getView());
    }
}
