package androidx.recyclerview.widget;

import A.AbstractC0032a;

/* loaded from: classes3.dex */
public final class C0 {

    /* renamed from: a, reason: collision with root package name */
    public int f21946a;

    /* renamed from: b, reason: collision with root package name */
    public int f21947b;

    /* renamed from: c, reason: collision with root package name */
    public int f21948c;

    /* renamed from: d, reason: collision with root package name */
    public int f21949d;

    /* renamed from: e, reason: collision with root package name */
    public int f21950e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f21951f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f21952g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f21953h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f21954i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f21955j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f21956k;

    /* renamed from: l, reason: collision with root package name */
    public int f21957l;
    public long m;
    public int n;

    public final void a(int i10) {
        if ((this.f21949d & i10) != 0) {
            return;
        }
        throw new IllegalStateException("Layout state should be one of " + Integer.toBinaryString(i10) + " but it is " + Integer.toBinaryString(this.f21949d));
    }

    public final int b() {
        return this.f21952g ? this.f21947b - this.f21948c : this.f21950e;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("State{mTargetPosition=");
        sb2.append(this.f21946a);
        sb2.append(", mData=null, mItemCount=");
        sb2.append(this.f21950e);
        sb2.append(", mIsMeasuring=");
        sb2.append(this.f21954i);
        sb2.append(", mPreviousLayoutItemCount=");
        sb2.append(this.f21947b);
        sb2.append(", mDeletedInvisibleItemCountSincePreviousLayout=");
        sb2.append(this.f21948c);
        sb2.append(", mStructureChanged=");
        sb2.append(this.f21951f);
        sb2.append(", mInPreLayout=");
        sb2.append(this.f21952g);
        sb2.append(", mRunSimpleAnimations=");
        sb2.append(this.f21955j);
        sb2.append(", mRunPredictiveAnimations=");
        return AbstractC0032a.h(sb2, this.f21956k, '}');
    }
}
