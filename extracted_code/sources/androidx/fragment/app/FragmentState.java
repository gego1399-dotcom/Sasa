package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.lifecycle.EnumC1343q;

/* loaded from: classes3.dex */
final class FragmentState implements Parcelable {
    public static final Parcelable.Creator<FragmentState> CREATOR = new C1294b(4);

    /* renamed from: a, reason: collision with root package name */
    public final String f21420a;

    /* renamed from: b, reason: collision with root package name */
    public final String f21421b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f21422c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f21423d;

    /* renamed from: e, reason: collision with root package name */
    public final int f21424e;

    /* renamed from: f, reason: collision with root package name */
    public final int f21425f;

    /* renamed from: g, reason: collision with root package name */
    public final String f21426g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f21427h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f21428i;

    /* renamed from: j, reason: collision with root package name */
    public final boolean f21429j;

    /* renamed from: k, reason: collision with root package name */
    public final boolean f21430k;

    /* renamed from: l, reason: collision with root package name */
    public final int f21431l;
    public final String m;
    public final int n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean f21432o;

    public FragmentState(I i10) {
        this.f21420a = i10.getClass().getName();
        this.f21421b = i10.mWho;
        this.f21422c = i10.mFromLayout;
        this.f21423d = i10.mInDynamicContainer;
        this.f21424e = i10.mFragmentId;
        this.f21425f = i10.mContainerId;
        this.f21426g = i10.mTag;
        this.f21427h = i10.mRetainInstance;
        this.f21428i = i10.mRemoving;
        this.f21429j = i10.mDetached;
        this.f21430k = i10.mHidden;
        this.f21431l = i10.mMaxState.ordinal();
        this.m = i10.mTargetWho;
        this.n = i10.mTargetRequestCode;
        this.f21432o = i10.mUserVisibleHint;
    }

    public final I a(C1295b0 c1295b0) {
        I a2 = c1295b0.a(this.f21420a);
        a2.mWho = this.f21421b;
        a2.mFromLayout = this.f21422c;
        a2.mInDynamicContainer = this.f21423d;
        a2.mRestored = true;
        a2.mFragmentId = this.f21424e;
        a2.mContainerId = this.f21425f;
        a2.mTag = this.f21426g;
        a2.mRetainInstance = this.f21427h;
        a2.mRemoving = this.f21428i;
        a2.mDetached = this.f21429j;
        a2.mHidden = this.f21430k;
        a2.mMaxState = EnumC1343q.values()[this.f21431l];
        a2.mTargetWho = this.m;
        a2.mTargetRequestCode = this.n;
        a2.mUserVisibleHint = this.f21432o;
        return a2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("FragmentState{");
        sb2.append(this.f21420a);
        sb2.append(" (");
        sb2.append(this.f21421b);
        sb2.append(")}:");
        if (this.f21422c) {
            sb2.append(" fromLayout");
        }
        if (this.f21423d) {
            sb2.append(" dynamicContainer");
        }
        int i10 = this.f21425f;
        if (i10 != 0) {
            sb2.append(" id=0x");
            sb2.append(Integer.toHexString(i10));
        }
        String str = this.f21426g;
        if (str != null && !str.isEmpty()) {
            sb2.append(" tag=");
            sb2.append(str);
        }
        if (this.f21427h) {
            sb2.append(" retainInstance");
        }
        if (this.f21428i) {
            sb2.append(" removing");
        }
        if (this.f21429j) {
            sb2.append(" detached");
        }
        if (this.f21430k) {
            sb2.append(" hidden");
        }
        String str2 = this.m;
        if (str2 != null) {
            sb2.append(" targetWho=");
            sb2.append(str2);
            sb2.append(" targetRequestCode=");
            sb2.append(this.n);
        }
        if (this.f21432o) {
            sb2.append(" userVisibleHint");
        }
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f21420a);
        parcel.writeString(this.f21421b);
        parcel.writeInt(this.f21422c ? 1 : 0);
        parcel.writeInt(this.f21423d ? 1 : 0);
        parcel.writeInt(this.f21424e);
        parcel.writeInt(this.f21425f);
        parcel.writeString(this.f21426g);
        parcel.writeInt(this.f21427h ? 1 : 0);
        parcel.writeInt(this.f21428i ? 1 : 0);
        parcel.writeInt(this.f21429j ? 1 : 0);
        parcel.writeInt(this.f21430k ? 1 : 0);
        parcel.writeInt(this.f21431l);
        parcel.writeString(this.m);
        parcel.writeInt(this.n);
        parcel.writeInt(this.f21432o ? 1 : 0);
    }

    public FragmentState(Parcel parcel) {
        this.f21420a = parcel.readString();
        this.f21421b = parcel.readString();
        this.f21422c = parcel.readInt() != 0;
        this.f21423d = parcel.readInt() != 0;
        this.f21424e = parcel.readInt();
        this.f21425f = parcel.readInt();
        this.f21426g = parcel.readString();
        this.f21427h = parcel.readInt() != 0;
        this.f21428i = parcel.readInt() != 0;
        this.f21429j = parcel.readInt() != 0;
        this.f21430k = parcel.readInt() != 0;
        this.f21431l = parcel.readInt();
        this.m = parcel.readString();
        this.n = parcel.readInt();
        this.f21432o = parcel.readInt() != 0;
    }
}
