package F2;

import A.AbstractC0032a;
import C2.P;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import com.adjust.sdk.network.ErrorCodes;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.List;

/* loaded from: classes3.dex */
public final class C extends AbstractC0370c {

    /* renamed from: e, reason: collision with root package name */
    public final Context f4785e;

    /* renamed from: f, reason: collision with root package name */
    public l f4786f;

    /* renamed from: g, reason: collision with root package name */
    public AssetFileDescriptor f4787g;

    /* renamed from: h, reason: collision with root package name */
    public FileInputStream f4788h;

    /* renamed from: i, reason: collision with root package name */
    public long f4789i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f4790j;

    public C(Context context) {
        super(false);
        this.f4785e = context.getApplicationContext();
    }

    @Deprecated
    public static Uri buildRawResourceUri(int i10) {
        return Uri.parse("rawresource:///" + i10);
    }

    @Override // F2.InterfaceC0375h
    public final void close() {
        this.f4786f = null;
        try {
            try {
                FileInputStream fileInputStream = this.f4788h;
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
                this.f4788h = null;
                try {
                    try {
                        AssetFileDescriptor assetFileDescriptor = this.f4787g;
                        if (assetFileDescriptor != null) {
                            assetFileDescriptor.close();
                        }
                    } catch (IOException e10) {
                        throw new B(2000, e10, null);
                    }
                } finally {
                    this.f4787g = null;
                    if (this.f4790j) {
                        this.f4790j = false;
                        e();
                    }
                }
            } catch (IOException e11) {
                throw new B(2000, e11, null);
            }
        } catch (Throwable th2) {
            this.f4788h = null;
            try {
                try {
                    AssetFileDescriptor assetFileDescriptor2 = this.f4787g;
                    if (assetFileDescriptor2 != null) {
                        assetFileDescriptor2.close();
                    }
                    this.f4787g = null;
                    if (this.f4790j) {
                        this.f4790j = false;
                        e();
                    }
                    throw th2;
                } catch (IOException e12) {
                    throw new B(2000, e12, null);
                }
            } finally {
                this.f4787g = null;
                if (this.f4790j) {
                    this.f4790j = false;
                    e();
                }
            }
        }
    }

    @Override // F2.InterfaceC0375h
    public final long d(l lVar) {
        Resources resourcesForApplication;
        int parseInt;
        int i10;
        Resources resources;
        this.f4786f = lVar;
        g();
        Uri uri = lVar.f4842a;
        long j10 = lVar.f4848g;
        long j11 = lVar.f4847f;
        Uri normalizeScheme = uri.normalizeScheme();
        boolean equals = TextUtils.equals("rawresource", normalizeScheme.getScheme());
        Context context = this.f4785e;
        if (equals) {
            resources = context.getResources();
            List<String> pathSegments = normalizeScheme.getPathSegments();
            if (pathSegments.size() != 1) {
                throw new B(2000, null, "rawresource:// URI must have exactly one path element, found " + pathSegments.size());
            }
            try {
                i10 = Integer.parseInt(pathSegments.get(0));
            } catch (NumberFormatException unused) {
                throw new B(ErrorCodes.PROTOCOL_EXCEPTION, null, "Resource identifier must be an integer.");
            }
        } else {
            if (!TextUtils.equals("android.resource", normalizeScheme.getScheme())) {
                throw new B(ErrorCodes.PROTOCOL_EXCEPTION, null, "Unsupported URI scheme (" + normalizeScheme.getScheme() + "). Only android.resource is supported.");
            }
            String path = normalizeScheme.getPath();
            path.getClass();
            if (path.startsWith("/")) {
                path = path.substring(1);
            }
            String packageName = TextUtils.isEmpty(normalizeScheme.getHost()) ? context.getPackageName() : normalizeScheme.getHost();
            if (packageName.equals(context.getPackageName())) {
                resourcesForApplication = context.getResources();
            } else {
                try {
                    resourcesForApplication = context.getPackageManager().getResourcesForApplication(packageName);
                } catch (PackageManager.NameNotFoundException e10) {
                    throw new B(2005, e10, "Package in android.resource:// URI not found. Check http://g.co/dev/packagevisibility.");
                }
            }
            if (path.matches("\\d+")) {
                try {
                    parseInt = Integer.parseInt(path);
                } catch (NumberFormatException unused2) {
                    throw new B(ErrorCodes.PROTOCOL_EXCEPTION, null, "Resource identifier must be an integer.");
                }
            } else {
                parseInt = resourcesForApplication.getIdentifier(j0.f.i(packageName, ":", path), "raw", null);
                if (parseInt == 0) {
                    throw new B(2005, null, "Resource not found.");
                }
            }
            i10 = parseInt;
            resources = resourcesForApplication;
        }
        try {
            AssetFileDescriptor openRawResourceFd = resources.openRawResourceFd(i10);
            if (openRawResourceFd == null) {
                throw new B(2000, null, AbstractC0032a.e(normalizeScheme, "Resource is compressed: "));
            }
            this.f4787g = openRawResourceFd;
            long length = openRawResourceFd.getLength();
            FileInputStream fileInputStream = new FileInputStream(this.f4787g.getFileDescriptor());
            this.f4788h = fileInputStream;
            try {
                if (length != -1 && j11 > length) {
                    throw new B(2008, null, null);
                }
                long startOffset = this.f4787g.getStartOffset();
                long skip = fileInputStream.skip(startOffset + j11) - startOffset;
                if (skip != j11) {
                    throw new B(2008, null, null);
                }
                if (length == -1) {
                    FileChannel channel = fileInputStream.getChannel();
                    if (channel.size() == 0) {
                        this.f4789i = -1L;
                    } else {
                        long size = channel.size() - channel.position();
                        this.f4789i = size;
                        if (size < 0) {
                            throw new B(2008, null, null);
                        }
                    }
                } else {
                    long j12 = length - skip;
                    this.f4789i = j12;
                    if (j12 < 0) {
                        throw new i(2008);
                    }
                }
                if (j10 != -1) {
                    long j13 = this.f4789i;
                    this.f4789i = j13 == -1 ? j10 : Math.min(j13, j10);
                }
                this.f4790j = true;
                h(lVar);
                return j10 != -1 ? j10 : this.f4789i;
            } catch (B e11) {
                throw e11;
            } catch (IOException e12) {
                throw new B(2000, e12, null);
            }
        } catch (Resources.NotFoundException e13) {
            throw new B(2005, e13, null);
        }
    }

    @Override // F2.InterfaceC0375h
    public final Uri getUri() {
        l lVar = this.f4786f;
        if (lVar != null) {
            return lVar.f4842a;
        }
        return null;
    }

    @Override // z2.InterfaceC5383i
    public final int read(byte[] bArr, int i10, int i11) {
        if (i11 == 0) {
            return 0;
        }
        long j10 = this.f4789i;
        if (j10 != 0) {
            if (j10 != -1) {
                try {
                    i11 = (int) Math.min(j10, i11);
                } catch (IOException e10) {
                    throw new B(2000, e10, null);
                }
            }
            FileInputStream fileInputStream = this.f4788h;
            String str = P.f2293a;
            int read = fileInputStream.read(bArr, i10, i11);
            if (read != -1) {
                long j11 = this.f4789i;
                if (j11 != -1) {
                    this.f4789i = j11 - read;
                }
                a(read);
                return read;
            }
            if (this.f4789i != -1) {
                throw new B(2000, new EOFException(), "End of stream reached having not read sufficient data.");
            }
        }
        return -1;
    }
}
