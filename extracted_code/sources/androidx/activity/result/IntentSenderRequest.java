package androidx.activity.result;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;
import h5.C3546a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/activity/result/IntentSenderRequest;", "Landroid/os/Parcelable;", "Ak/h", "activity"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class IntentSenderRequest implements Parcelable {
    public static final Parcelable.Creator<IntentSenderRequest> CREATOR = new C3546a(2);

    /* renamed from: a, reason: collision with root package name */
    public final IntentSender f20208a;

    /* renamed from: b, reason: collision with root package name */
    public final Intent f20209b;

    /* renamed from: c, reason: collision with root package name */
    public final int f20210c;

    /* renamed from: d, reason: collision with root package name */
    public final int f20211d;

    public IntentSenderRequest(IntentSender intentSender, Intent intent, int i10, int i11) {
        Intrinsics.d(intentSender, "intentSender");
        this.f20208a = intentSender;
        this.f20209b = intent;
        this.f20210c = i10;
        this.f20211d = i11;
    }

    /* renamed from: a, reason: from getter */
    public final Intent getF20209b() {
        return this.f20209b;
    }

    /* renamed from: b, reason: from getter */
    public final int getF20210c() {
        return this.f20210c;
    }

    /* renamed from: c, reason: from getter */
    public final int getF20211d() {
        return this.f20211d;
    }

    /* renamed from: d, reason: from getter */
    public final IntentSender getF20208a() {
        return this.f20208a;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i10) {
        Intrinsics.d(dest, "dest");
        dest.writeParcelable(this.f20208a, i10);
        dest.writeParcelable(this.f20209b, i10);
        dest.writeInt(this.f20210c);
        dest.writeInt(this.f20211d);
    }
}
