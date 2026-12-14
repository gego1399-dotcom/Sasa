package androidx.core.app;

import A4.a;
import A4.b;
import A4.c;
import android.app.PendingIntent;
import android.os.Parcel;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;

/* loaded from: classes3.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(a aVar) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        c cVar = remoteActionCompat.f21152a;
        boolean z5 = true;
        if (aVar.e(1)) {
            cVar = aVar.h();
        }
        remoteActionCompat.f21152a = (IconCompat) cVar;
        CharSequence charSequence = remoteActionCompat.f21153b;
        if (aVar.e(2)) {
            charSequence = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((b) aVar).f634e);
        }
        remoteActionCompat.f21153b = charSequence;
        CharSequence charSequence2 = remoteActionCompat.f21154c;
        if (aVar.e(3)) {
            charSequence2 = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((b) aVar).f634e);
        }
        remoteActionCompat.f21154c = charSequence2;
        remoteActionCompat.f21155d = (PendingIntent) aVar.g(remoteActionCompat.f21155d, 4);
        boolean z6 = remoteActionCompat.f21156e;
        if (aVar.e(5)) {
            z6 = ((b) aVar).f634e.readInt() != 0;
        }
        remoteActionCompat.f21156e = z6;
        boolean z10 = remoteActionCompat.f21157f;
        if (!aVar.e(6)) {
            z5 = z10;
        } else if (((b) aVar).f634e.readInt() == 0) {
            z5 = false;
        }
        remoteActionCompat.f21157f = z5;
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, a aVar) {
        aVar.getClass();
        IconCompat iconCompat = remoteActionCompat.f21152a;
        aVar.i(1);
        aVar.k(iconCompat);
        CharSequence charSequence = remoteActionCompat.f21153b;
        aVar.i(2);
        Parcel parcel = ((b) aVar).f634e;
        TextUtils.writeToParcel(charSequence, parcel, 0);
        CharSequence charSequence2 = remoteActionCompat.f21154c;
        aVar.i(3);
        TextUtils.writeToParcel(charSequence2, parcel, 0);
        PendingIntent pendingIntent = remoteActionCompat.f21155d;
        aVar.i(4);
        parcel.writeParcelable(pendingIntent, 0);
        boolean z5 = remoteActionCompat.f21156e;
        aVar.i(5);
        parcel.writeInt(z5 ? 1 : 0);
        boolean z6 = remoteActionCompat.f21157f;
        aVar.i(6);
        parcel.writeInt(z6 ? 1 : 0);
    }
}
