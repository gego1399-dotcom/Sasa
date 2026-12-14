package L6;

import Fi.N;
import android.util.Log;
import com.adjust.sdk.Constants;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;

/* loaded from: classes3.dex */
public final class l implements C6.e {

    /* renamed from: a, reason: collision with root package name */
    public static final byte[] f9754a = "Exif\u0000\u0000".getBytes(Charset.forName(Constants.ENCODING));

    /* renamed from: b, reason: collision with root package name */
    public static final int[] f9755b = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8};

    public static int e(k kVar, F6.f fVar) {
        int i10;
        try {
            int c2 = kVar.c();
            if ((c2 & 65496) != 65496 && c2 != 19789 && c2 != 18761) {
                Log.isLoggable("DfltImageHeaderParser", 3);
                return -1;
            }
            while (true) {
                if (kVar.n() == 255) {
                    short n = kVar.n();
                    if (n == 218) {
                        break;
                    }
                    if (n != 217) {
                        i10 = kVar.c() - 2;
                        if (n == 225) {
                            break;
                        }
                        long j10 = i10;
                        if (kVar.skip(j10) != j10) {
                            Log.isLoggable("DfltImageHeaderParser", 3);
                            break;
                        }
                    } else {
                        Log.isLoggable("DfltImageHeaderParser", 3);
                        break;
                    }
                } else {
                    Log.isLoggable("DfltImageHeaderParser", 3);
                    break;
                }
            }
            i10 = -1;
            if (i10 == -1) {
                Log.isLoggable("DfltImageHeaderParser", 3);
                return -1;
            }
            byte[] bArr = (byte[]) fVar.o(i10, byte[].class);
            try {
                return g(kVar, bArr, i10);
            } finally {
                fVar.s(bArr);
            }
        } catch (j unused) {
            return -1;
        }
    }

    public static ImageHeaderParser$ImageType f(k kVar) {
        try {
            int c2 = kVar.c();
            if (c2 == 65496) {
                return ImageHeaderParser$ImageType.JPEG;
            }
            int n = (c2 << 8) | kVar.n();
            if (n == 4671814) {
                return ImageHeaderParser$ImageType.GIF;
            }
            int n3 = (n << 8) | kVar.n();
            if (n3 == -1991225785) {
                kVar.skip(21L);
                try {
                    return kVar.n() >= 3 ? ImageHeaderParser$ImageType.PNG_A : ImageHeaderParser$ImageType.PNG;
                } catch (j unused) {
                    return ImageHeaderParser$ImageType.PNG;
                }
            }
            if (n3 == 1380533830) {
                kVar.skip(4L);
                if (((kVar.c() << 16) | kVar.c()) != 1464156752) {
                    return ImageHeaderParser$ImageType.UNKNOWN;
                }
                int c4 = (kVar.c() << 16) | kVar.c();
                if ((c4 & (-256)) != 1448097792) {
                    return ImageHeaderParser$ImageType.UNKNOWN;
                }
                int i10 = c4 & 255;
                if (i10 == 88) {
                    kVar.skip(4L);
                    short n10 = kVar.n();
                    return (n10 & 2) != 0 ? ImageHeaderParser$ImageType.ANIMATED_WEBP : (n10 & 16) != 0 ? ImageHeaderParser$ImageType.WEBP_A : ImageHeaderParser$ImageType.WEBP;
                }
                if (i10 != 76) {
                    return ImageHeaderParser$ImageType.WEBP;
                }
                kVar.skip(4L);
                return (kVar.n() & 8) != 0 ? ImageHeaderParser$ImageType.WEBP_A : ImageHeaderParser$ImageType.WEBP;
            }
            if (((kVar.c() << 16) | kVar.c()) != 1718909296) {
                return ImageHeaderParser$ImageType.UNKNOWN;
            }
            int c10 = (kVar.c() << 16) | kVar.c();
            if (c10 == 1635150195) {
                return ImageHeaderParser$ImageType.ANIMATED_AVIF;
            }
            int i11 = 0;
            boolean z5 = c10 == 1635150182;
            kVar.skip(4L);
            int i12 = n3 - 16;
            if (i12 % 4 == 0) {
                while (i11 < 5 && i12 > 0) {
                    int c11 = (kVar.c() << 16) | kVar.c();
                    if (c11 == 1635150195) {
                        return ImageHeaderParser$ImageType.ANIMATED_AVIF;
                    }
                    if (c11 == 1635150182) {
                        z5 = true;
                    }
                    i11++;
                    i12 -= 4;
                }
            }
            return z5 ? ImageHeaderParser$ImageType.AVIF : ImageHeaderParser$ImageType.UNKNOWN;
        } catch (j unused2) {
            return ImageHeaderParser$ImageType.UNKNOWN;
        }
    }

    public static int g(k kVar, byte[] bArr, int i10) {
        ByteOrder byteOrder;
        if (kVar.l(i10, bArr) != i10) {
            Log.isLoggable("DfltImageHeaderParser", 3);
            return -1;
        }
        byte[] bArr2 = f9754a;
        boolean z5 = bArr != null && i10 > bArr2.length;
        if (z5) {
            int i11 = 0;
            while (true) {
                if (i11 >= bArr2.length) {
                    break;
                }
                if (bArr[i11] != bArr2[i11]) {
                    z5 = false;
                    break;
                }
                i11++;
            }
        }
        if (!z5) {
            Log.isLoggable("DfltImageHeaderParser", 3);
            return -1;
        }
        ByteBuffer byteBuffer = (ByteBuffer) ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN).limit(i10);
        short s6 = byteBuffer.remaining() - 6 >= 2 ? byteBuffer.getShort(6) : (short) -1;
        if (s6 == 18761) {
            byteOrder = ByteOrder.LITTLE_ENDIAN;
        } else if (s6 != 19789) {
            Log.isLoggable("DfltImageHeaderParser", 3);
            byteOrder = ByteOrder.BIG_ENDIAN;
        } else {
            byteOrder = ByteOrder.BIG_ENDIAN;
        }
        byteBuffer.order(byteOrder);
        int i12 = byteBuffer.remaining() - 10 >= 4 ? byteBuffer.getInt(10) : -1;
        int i13 = i12 + 6;
        short s10 = byteBuffer.remaining() - i13 >= 2 ? byteBuffer.getShort(i13) : (short) -1;
        for (int i14 = 0; i14 < s10; i14++) {
            int i15 = (i14 * 12) + i12 + 8;
            if ((byteBuffer.remaining() - i15 >= 2 ? byteBuffer.getShort(i15) : (short) -1) == 274) {
                int i16 = i15 + 2;
                short s11 = byteBuffer.remaining() - i16 >= 2 ? byteBuffer.getShort(i16) : (short) -1;
                if (s11 < 1 || s11 > 12) {
                    Log.isLoggable("DfltImageHeaderParser", 3);
                } else {
                    int i17 = i15 + 4;
                    int i18 = byteBuffer.remaining() - i17 >= 4 ? byteBuffer.getInt(i17) : -1;
                    if (i18 < 0) {
                        Log.isLoggable("DfltImageHeaderParser", 3);
                    } else {
                        Log.isLoggable("DfltImageHeaderParser", 3);
                        int i19 = i18 + f9755b[s11];
                        if (i19 > 4) {
                            Log.isLoggable("DfltImageHeaderParser", 3);
                        } else {
                            int i20 = i15 + 8;
                            if (i20 < 0 || i20 > byteBuffer.remaining()) {
                                Log.isLoggable("DfltImageHeaderParser", 3);
                            } else {
                                if (i19 >= 0 && i19 + i20 <= byteBuffer.remaining()) {
                                    if (byteBuffer.remaining() - i20 >= 2) {
                                        return byteBuffer.getShort(i20);
                                    }
                                    return -1;
                                }
                                Log.isLoggable("DfltImageHeaderParser", 3);
                            }
                        }
                    }
                }
            }
        }
        return -1;
    }

    @Override // C6.e
    public final int a(ByteBuffer byteBuffer, F6.f fVar) {
        i iVar = new i(0, byteBuffer);
        Y6.g.c(fVar, "Argument must not be null");
        return e(iVar, fVar);
    }

    @Override // C6.e
    public final ImageHeaderParser$ImageType b(ByteBuffer byteBuffer) {
        Y6.g.c(byteBuffer, "Argument must not be null");
        return f(new i(0, byteBuffer));
    }

    @Override // C6.e
    public final ImageHeaderParser$ImageType c(InputStream inputStream) {
        return f(new N(16, inputStream));
    }

    @Override // C6.e
    public final int d(InputStream inputStream, F6.f fVar) {
        N n = new N(16, inputStream);
        Y6.g.c(fVar, "Argument must not be null");
        return e(n, fVar);
    }
}
