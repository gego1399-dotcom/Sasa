package ce;

import java.io.IOException;
import java.io.Reader;
import java.nio.CharBuffer;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes3.dex */
public final class b extends Reader {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f23723a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f23724b = false;

    /* renamed from: c, reason: collision with root package name */
    public int f23725c;

    /* renamed from: e, reason: collision with root package name */
    public int f23727e = this.f23725c;

    /* renamed from: d, reason: collision with root package name */
    public int f23726d;

    /* renamed from: f, reason: collision with root package name */
    public int f23728f = this.f23726d;

    /* renamed from: g, reason: collision with root package name */
    public boolean f23729g = false;

    public b() {
        this.f23723a = null;
        this.f23723a = new ArrayList();
    }

    public final long a(long j10) {
        long j11 = 0;
        while (this.f23726d < this.f23723a.size() && j11 < j10) {
            String c2 = c();
            long j12 = j10 - j11;
            long length = c2 == null ? 0 : c2.length() - this.f23725c;
            if (j12 < length) {
                this.f23725c = (int) (this.f23725c + j12);
                j11 += j12;
            } else {
                j11 += length;
                this.f23725c = 0;
                this.f23726d++;
            }
        }
        return j11;
    }

    public final void b() {
        if (this.f23724b) {
            throw new IOException("Stream already closed");
        }
        if (!this.f23729g) {
            throw new IOException("Reader needs to be frozen before read operations can be called");
        }
    }

    public final String c() {
        int i10 = this.f23726d;
        ArrayList arrayList = this.f23723a;
        if (i10 < arrayList.size()) {
            return (String) arrayList.get(this.f23726d);
        }
        return null;
    }

    @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        b();
        this.f23724b = true;
    }

    @Override // java.io.Reader
    public final void mark(int i10) {
        b();
        this.f23727e = this.f23725c;
        this.f23728f = this.f23726d;
    }

    @Override // java.io.Reader
    public final boolean markSupported() {
        return true;
    }

    @Override // java.io.Reader, java.lang.Readable
    public final int read(CharBuffer charBuffer) {
        b();
        int remaining = charBuffer.remaining();
        String c2 = c();
        int i10 = 0;
        while (remaining > 0 && c2 != null) {
            int min = Math.min(c2.length() - this.f23725c, remaining);
            String str = (String) this.f23723a.get(this.f23726d);
            int i11 = this.f23725c;
            charBuffer.put(str, i11, i11 + min);
            remaining -= min;
            i10 += min;
            a(min);
            c2 = c();
        }
        if (i10 > 0 || c2 != null) {
            return i10;
        }
        return -1;
    }

    @Override // java.io.Reader
    public final boolean ready() {
        b();
        return true;
    }

    @Override // java.io.Reader
    public final void reset() {
        this.f23725c = this.f23727e;
        this.f23726d = this.f23728f;
    }

    @Override // java.io.Reader
    public final long skip(long j10) {
        b();
        return a(j10);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        Iterator it = this.f23723a.iterator();
        while (it.hasNext()) {
            sb2.append((String) it.next());
        }
        return sb2.toString();
    }

    @Override // java.io.Reader
    public final int read() {
        b();
        String c2 = c();
        if (c2 == null) {
            return -1;
        }
        char charAt = c2.charAt(this.f23725c);
        a(1L);
        return charAt;
    }

    @Override // java.io.Reader
    public final int read(char[] cArr, int i10, int i11) {
        b();
        String c2 = c();
        int i12 = 0;
        while (c2 != null && i12 < i11) {
            String c4 = c();
            int min = Math.min(c4 == null ? 0 : c4.length() - this.f23725c, i11 - i12);
            int i13 = this.f23725c;
            c2.getChars(i13, i13 + min, cArr, i10 + i12);
            i12 += min;
            a(min);
            c2 = c();
        }
        if (i12 > 0 || c2 != null) {
            return i12;
        }
        return -1;
    }
}
