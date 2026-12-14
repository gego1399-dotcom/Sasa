package com.google.android.material.internal;

import Dc.i;
import R1.W;
import android.R;
import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Checkable;
import androidx.appcompat.widget.C1265z;
import androidx.customview.view.AbsSavedState;

/* loaded from: classes3.dex */
public class CheckableImageButton extends C1265z implements Checkable {

    /* renamed from: d, reason: collision with root package name */
    public static final int[] f31343d = {R.attr.state_checked};

    /* renamed from: a, reason: collision with root package name */
    public boolean f31344a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f31345b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f31346c;

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* renamed from: c, reason: collision with root package name */
        public boolean f31347c;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f31347c = parcel.readInt() == 1;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f31347c ? 1 : 0);
        }
    }

    public CheckableImageButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, com.talabat.R.attr.imageButtonStyle);
        this.f31345b = true;
        this.f31346c = true;
        W.l(this, new i(2, this));
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return this.f31344a;
    }

    @Override // android.widget.ImageView, android.view.View
    public final int[] onCreateDrawableState(int i10) {
        return this.f31344a ? View.mergeDrawableStates(super.onCreateDrawableState(i10 + 1), f31343d) : super.onCreateDrawableState(i10);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.f21199a);
        setChecked(savedState.f31347c);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f31347c = this.f31344a;
        return savedState;
    }

    public void setCheckable(boolean z5) {
        if (this.f31345b != z5) {
            this.f31345b = z5;
            sendAccessibilityEvent(0);
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z5) {
        if (!this.f31345b || this.f31344a == z5) {
            return;
        }
        this.f31344a = z5;
        refreshDrawableState();
        sendAccessibilityEvent(2048);
    }

    public void setPressable(boolean z5) {
        this.f31346c = z5;
    }

    @Override // android.view.View
    public void setPressed(boolean z5) {
        if (this.f31346c) {
            super.setPressed(z5);
        }
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        setChecked(!this.f31344a);
    }
}
