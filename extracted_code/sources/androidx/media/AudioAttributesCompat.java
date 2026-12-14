package androidx.media;

import A4.c;
import android.util.SparseIntArray;

/* loaded from: classes3.dex */
public class AudioAttributesCompat implements c {

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f21761b = 0;

    /* renamed from: a, reason: collision with root package name */
    public AudioAttributesImpl f21762a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sparseIntArray.put(5, 1);
        sparseIntArray.put(6, 2);
        sparseIntArray.put(7, 2);
        sparseIntArray.put(8, 1);
        sparseIntArray.put(9, 1);
        sparseIntArray.put(10, 1);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof AudioAttributesCompat)) {
            return false;
        }
        AudioAttributesCompat audioAttributesCompat = (AudioAttributesCompat) obj;
        AudioAttributesImpl audioAttributesImpl = this.f21762a;
        return audioAttributesImpl == null ? audioAttributesCompat.f21762a == null : audioAttributesImpl.equals(audioAttributesCompat.f21762a);
    }

    public final int hashCode() {
        return this.f21762a.hashCode();
    }

    public final String toString() {
        return this.f21762a.toString();
    }
}
