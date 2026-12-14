package F2;

import C2.P;
import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.Bundle;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.Objects;

/* renamed from: F2.e, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0372e extends AbstractC0370c {

    /* renamed from: e, reason: collision with root package name */
    public final ContentResolver f4816e;

    /* renamed from: f, reason: collision with root package name */
    public Uri f4817f;

    /* renamed from: g, reason: collision with root package name */
    public AssetFileDescriptor f4818g;

    /* renamed from: h, reason: collision with root package name */
    public FileInputStream f4819h;

    /* renamed from: i, reason: collision with root package name */
    public long f4820i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f4821j;

    public C0372e(Context context) {
        super(false);
        this.f4816e = context.getContentResolver();
    }

    @Override // F2.InterfaceC0375h
    public final void close() {
        this.f4817f = null;
        try {
            try {
                FileInputStream fileInputStream = this.f4819h;
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
                this.f4819h = null;
                try {
                    try {
                        AssetFileDescriptor assetFileDescriptor = this.f4818g;
                        if (assetFileDescriptor != null) {
                            assetFileDescriptor.close();
                        }
                    } catch (IOException e10) {
                        throw new C0371d(2000, e10);
                    }
                } finally {
                    this.f4818g = null;
                    if (this.f4821j) {
                        this.f4821j = false;
                        e();
                    }
                }
            } catch (IOException e11) {
                throw new C0371d(2000, e11);
            }
        } catch (Throwable th2) {
            this.f4819h = null;
            try {
                try {
                    AssetFileDescriptor assetFileDescriptor2 = this.f4818g;
                    if (assetFileDescriptor2 != null) {
                        assetFileDescriptor2.close();
                    }
                    this.f4818g = null;
                    if (this.f4821j) {
                        this.f4821j = false;
                        e();
                    }
                    throw th2;
                } catch (IOException e12) {
                    throw new C0371d(2000, e12);
                }
            } finally {
                this.f4818g = null;
                if (this.f4821j) {
                    this.f4821j = false;
                    e();
                }
            }
        }
    }

    @Override // F2.InterfaceC0375h
    public final long d(l lVar) {
        int i10;
        AssetFileDescriptor openAssetFileDescriptor;
        try {
            try {
                Uri uri = lVar.f4842a;
                long j10 = lVar.f4848g;
                long j11 = lVar.f4847f;
                Uri normalizeScheme = uri.normalizeScheme();
                this.f4817f = normalizeScheme;
                g();
                boolean equals = Objects.equals(normalizeScheme.getScheme(), RemoteMessageConst.Notification.CONTENT);
                ContentResolver contentResolver = this.f4816e;
                if (equals) {
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("android.provider.extra.ACCEPT_ORIGINAL_MEDIA_FORMAT", true);
                    openAssetFileDescriptor = contentResolver.openTypedAssetFileDescriptor(normalizeScheme, "*/*", bundle);
                } else {
                    openAssetFileDescriptor = contentResolver.openAssetFileDescriptor(normalizeScheme, "r");
                }
                this.f4818g = openAssetFileDescriptor;
                if (openAssetFileDescriptor == null) {
                    i10 = 2000;
                    try {
                        throw new C0371d(2000, new IOException("Could not open file descriptor for: " + normalizeScheme));
                    } catch (IOException e10) {
                        e = e10;
                        if (e instanceof FileNotFoundException) {
                            i10 = 2005;
                        }
                        throw new C0371d(i10, e);
                    }
                }
                long length = openAssetFileDescriptor.getLength();
                FileInputStream fileInputStream = new FileInputStream(openAssetFileDescriptor.getFileDescriptor());
                this.f4819h = fileInputStream;
                if (length != -1 && j11 > length) {
                    throw new C0371d(2008, null);
                }
                long startOffset = openAssetFileDescriptor.getStartOffset();
                long skip = fileInputStream.skip(startOffset + j11) - startOffset;
                if (skip != j11) {
                    throw new C0371d(2008, null);
                }
                if (length == -1) {
                    FileChannel channel = fileInputStream.getChannel();
                    long size = channel.size();
                    if (size == 0) {
                        this.f4820i = -1L;
                    } else {
                        long position = size - channel.position();
                        this.f4820i = position;
                        if (position < 0) {
                            throw new C0371d(2008, null);
                        }
                    }
                } else {
                    long j12 = length - skip;
                    this.f4820i = j12;
                    if (j12 < 0) {
                        throw new C0371d(2008, null);
                    }
                }
                if (j10 != -1) {
                    long j13 = this.f4820i;
                    this.f4820i = j13 == -1 ? j10 : Math.min(j13, j10);
                }
                this.f4821j = true;
                h(lVar);
                return j10 != -1 ? j10 : this.f4820i;
            } catch (IOException e11) {
                e = e11;
                i10 = 2000;
            }
        } catch (C0371d e12) {
            throw e12;
        }
    }

    @Override // F2.InterfaceC0375h
    public final Uri getUri() {
        return this.f4817f;
    }

    @Override // z2.InterfaceC5383i
    public final int read(byte[] bArr, int i10, int i11) {
        if (i11 == 0) {
            return 0;
        }
        long j10 = this.f4820i;
        if (j10 == 0) {
            return -1;
        }
        if (j10 != -1) {
            try {
                i11 = (int) Math.min(j10, i11);
            } catch (IOException e10) {
                throw new C0371d(2000, e10);
            }
        }
        FileInputStream fileInputStream = this.f4819h;
        String str = P.f2293a;
        int read = fileInputStream.read(bArr, i10, i11);
        if (read == -1) {
            return -1;
        }
        long j11 = this.f4820i;
        if (j11 != -1) {
            this.f4820i = j11 - read;
        }
        a(read);
        return read;
    }
}
