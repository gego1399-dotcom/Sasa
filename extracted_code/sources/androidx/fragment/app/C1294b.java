package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* renamed from: androidx.fragment.app.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1294b implements Parcelable.Creator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21478a;

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f21478a) {
            case 0:
                return new BackStackRecordState(parcel);
            case 1:
                return new BackStackState(parcel);
            case 2:
                FragmentManager$LaunchedFragmentInfo fragmentManager$LaunchedFragmentInfo = new FragmentManager$LaunchedFragmentInfo();
                fragmentManager$LaunchedFragmentInfo.f21410a = parcel.readString();
                fragmentManager$LaunchedFragmentInfo.f21411b = parcel.readInt();
                return fragmentManager$LaunchedFragmentInfo;
            case 3:
                FragmentManagerState fragmentManagerState = new FragmentManagerState();
                fragmentManagerState.f21416e = null;
                fragmentManagerState.f21417f = new ArrayList();
                fragmentManagerState.f21418g = new ArrayList();
                fragmentManagerState.f21412a = parcel.createStringArrayList();
                fragmentManagerState.f21413b = parcel.createStringArrayList();
                fragmentManagerState.f21414c = (BackStackRecordState[]) parcel.createTypedArray(BackStackRecordState.CREATOR);
                fragmentManagerState.f21415d = parcel.readInt();
                fragmentManagerState.f21416e = parcel.readString();
                fragmentManagerState.f21417f = parcel.createStringArrayList();
                fragmentManagerState.f21418g = parcel.createTypedArrayList(BackStackState.CREATOR);
                fragmentManagerState.f21419h = parcel.createTypedArrayList(FragmentManager$LaunchedFragmentInfo.CREATOR);
                return fragmentManagerState;
            default:
                return new FragmentState(parcel);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i10) {
        switch (this.f21478a) {
            case 0:
                return new BackStackRecordState[i10];
            case 1:
                return new BackStackState[i10];
            case 2:
                return new FragmentManager$LaunchedFragmentInfo[i10];
            case 3:
                return new FragmentManagerState[i10];
            default:
                return new FragmentState[i10];
        }
    }
}
