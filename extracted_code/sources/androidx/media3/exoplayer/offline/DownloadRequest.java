package androidx.media3.exoplayer.offline;

import C2.P;
import P4.y;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.StreamKey;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import lc.m;
import mi.AbstractC4307q;

/* loaded from: classes3.dex */
public final class DownloadRequest implements Parcelable {
    public static final Parcelable.Creator<DownloadRequest> CREATOR = new m(29);

    /* renamed from: a, reason: collision with root package name */
    public final String f21841a;

    /* renamed from: b, reason: collision with root package name */
    public final Uri f21842b;

    /* renamed from: c, reason: collision with root package name */
    public final String f21843c;

    /* renamed from: d, reason: collision with root package name */
    public final List f21844d;

    /* renamed from: e, reason: collision with root package name */
    public final byte[] f21845e;

    /* renamed from: f, reason: collision with root package name */
    public final String f21846f;

    /* renamed from: g, reason: collision with root package name */
    public final byte[] f21847g;

    /* renamed from: h, reason: collision with root package name */
    public final ByteRange f21848h;

    /* renamed from: i, reason: collision with root package name */
    public final TimeRange f21849i;

    public static final class ByteRange implements Parcelable {
        public static final Parcelable.Creator<ByteRange> CREATOR = new b();

        /* renamed from: a, reason: collision with root package name */
        public final long f21850a;

        /* renamed from: b, reason: collision with root package name */
        public final long f21851b;

        public ByteRange(Parcel parcel) {
            long readLong = parcel.readLong();
            long readLong2 = parcel.readLong();
            y.k(readLong >= 0);
            y.k(readLong2 >= 0 || readLong2 == -1);
            this.f21850a = readLong;
            this.f21851b = readLong2;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof ByteRange)) {
                return false;
            }
            ByteRange byteRange = (ByteRange) obj;
            return this.f21850a == byteRange.f21850a && this.f21851b == byteRange.f21851b;
        }

        public final int hashCode() {
            return (((int) this.f21850a) * 961) + ((int) this.f21851b);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            parcel.writeLong(this.f21850a);
            parcel.writeLong(this.f21851b);
        }
    }

    public static final class TimeRange implements Parcelable {
        public static final Parcelable.Creator<TimeRange> CREATOR = new c();

        /* renamed from: a, reason: collision with root package name */
        public final long f21852a;

        /* renamed from: b, reason: collision with root package name */
        public final long f21853b;

        public TimeRange(Parcel parcel) {
            long readLong = parcel.readLong();
            long readLong2 = parcel.readLong();
            y.k(readLong2 >= 0 || readLong2 == -9223372036854775807L);
            this.f21852a = readLong;
            this.f21853b = readLong2;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof TimeRange)) {
                return false;
            }
            TimeRange timeRange = (TimeRange) obj;
            return this.f21852a == timeRange.f21852a && this.f21853b == timeRange.f21853b;
        }

        public final int hashCode() {
            return (((int) this.f21852a) * 961) + ((int) this.f21853b);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            parcel.writeLong(this.f21852a);
            parcel.writeLong(this.f21853b);
        }
    }

    public DownloadRequest(String str, Uri uri, String str2, List list, byte[] bArr, String str3, byte[] bArr2, ByteRange byteRange, TimeRange timeRange) {
        int J10 = P.J(uri, str2);
        if (J10 == 0 || J10 == 2 || J10 == 1) {
            y.f(J10, "customCacheKey must be null for type: %s", str3 == null);
            this.f21848h = null;
            this.f21849i = timeRange;
        } else {
            this.f21848h = byteRange;
            this.f21849i = null;
        }
        this.f21841a = str;
        this.f21842b = uri;
        this.f21843c = str2;
        ArrayList arrayList = new ArrayList(list);
        Collections.sort(arrayList);
        this.f21844d = Collections.unmodifiableList(arrayList);
        this.f21845e = bArr != null ? Arrays.copyOf(bArr, bArr.length) : null;
        this.f21846f = str3;
        this.f21847g = bArr2 != null ? Arrays.copyOf(bArr2, bArr2.length) : P.f2294b;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof DownloadRequest)) {
            return false;
        }
        DownloadRequest downloadRequest = (DownloadRequest) obj;
        return this.f21841a.equals(downloadRequest.f21841a) && this.f21842b.equals(downloadRequest.f21842b) && Objects.equals(this.f21843c, downloadRequest.f21843c) && this.f21844d.equals(downloadRequest.f21844d) && Arrays.equals(this.f21845e, downloadRequest.f21845e) && Objects.equals(this.f21846f, downloadRequest.f21846f) && Arrays.equals(this.f21847g, downloadRequest.f21847g) && Objects.equals(this.f21848h, downloadRequest.f21848h) && Objects.equals(this.f21849i, downloadRequest.f21849i);
    }

    public final int hashCode() {
        int hashCode = (this.f21842b.hashCode() + (this.f21841a.hashCode() * 961)) * 31;
        String str = this.f21843c;
        int d7 = AbstractC4307q.d((this.f21844d.hashCode() + ((hashCode + (str != null ? str.hashCode() : 0)) * 31)) * 31, 31, this.f21845e);
        String str2 = this.f21846f;
        int d8 = AbstractC4307q.d((d7 + (str2 != null ? str2.hashCode() : 0)) * 31, 31, this.f21847g);
        ByteRange byteRange = this.f21848h;
        int hashCode2 = (d8 + (byteRange != null ? byteRange.hashCode() : 0)) * 31;
        TimeRange timeRange = this.f21849i;
        return hashCode2 + (timeRange != null ? timeRange.hashCode() : 0);
    }

    public final String toString() {
        return this.f21843c + ":" + this.f21841a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f21841a);
        parcel.writeString(this.f21842b.toString());
        parcel.writeString(this.f21843c);
        List list = this.f21844d;
        parcel.writeInt(list.size());
        for (int i11 = 0; i11 < list.size(); i11++) {
            parcel.writeParcelable((Parcelable) list.get(i11), 0);
        }
        parcel.writeByteArray(this.f21845e);
        parcel.writeString(this.f21846f);
        parcel.writeByteArray(this.f21847g);
        parcel.writeParcelable(this.f21848h, 0);
        parcel.writeParcelable(this.f21849i, 0);
    }

    public DownloadRequest(Parcel parcel) {
        String readString = parcel.readString();
        String str = P.f2293a;
        this.f21841a = readString;
        this.f21842b = Uri.parse(parcel.readString());
        this.f21843c = parcel.readString();
        int readInt = parcel.readInt();
        ArrayList arrayList = new ArrayList(readInt);
        for (int i10 = 0; i10 < readInt; i10++) {
            arrayList.add((StreamKey) parcel.readParcelable(StreamKey.class.getClassLoader()));
        }
        this.f21844d = Collections.unmodifiableList(arrayList);
        this.f21845e = parcel.createByteArray();
        this.f21846f = parcel.readString();
        this.f21847g = parcel.createByteArray();
        this.f21848h = (ByteRange) parcel.readParcelable(ByteRange.class.getClassLoader());
        this.f21849i = (TimeRange) parcel.readParcelable(TimeRange.class.getClassLoader());
    }
}
