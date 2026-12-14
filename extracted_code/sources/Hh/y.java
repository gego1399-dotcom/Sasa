package Hh;

import com.adjust.sdk.Constants;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: classes4.dex */
public final class y {

    /* renamed from: a, reason: collision with root package name */
    public long f6639a;

    /* renamed from: b, reason: collision with root package name */
    public int f6640b;

    /* renamed from: c, reason: collision with root package name */
    public long f6641c;

    /* renamed from: d, reason: collision with root package name */
    public long f6642d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f6643e;

    /* renamed from: f, reason: collision with root package name */
    public int f6644f;

    /* renamed from: g, reason: collision with root package name */
    public String f6645g;

    public final ByteBuffer a() {
        long j10;
        long j11;
        try {
            String str = this.f6645g;
            byte[] bytes = str == null ? null : str.getBytes(Constants.ENCODING);
            int length = bytes == null ? 0 : bytes.length;
            ByteBuffer allocateDirect = ByteBuffer.allocateDirect(length + 56);
            allocateDirect.order(ByteOrder.LITTLE_ENDIAN);
            allocateDirect.putLong(length);
            allocateDirect.putLong(this.f6639a);
            int i10 = this.f6640b;
            if (i10 == 1) {
                j10 = 0;
            } else if (i10 == 2) {
                j10 = 1;
            } else {
                if (i10 != 3) {
                    throw null;
                }
                j10 = 2;
            }
            allocateDirect.putLong(j10);
            allocateDirect.putLong(this.f6641c);
            allocateDirect.putLong(this.f6642d);
            allocateDirect.putLong(this.f6643e ? 1L : 0L);
            int i11 = this.f6644f;
            if (i11 == 1) {
                j11 = 0;
            } else if (i11 == 2) {
                j11 = 1;
            } else if (i11 == 3) {
                j11 = 2;
            } else if (i11 == 4) {
                j11 = 3;
            } else {
                if (i11 != 5) {
                    throw null;
                }
                j11 = 4;
            }
            allocateDirect.putLong(j11);
            if (bytes != null) {
                allocateDirect.put(bytes);
            }
            return allocateDirect;
        } catch (UnsupportedEncodingException unused) {
            throw new AssertionError("UTF-8 not supported");
        }
    }
}
