package kotlin.io;

import P4.y;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.nio.charset.Charset;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(d1 = {"kotlin/io/FilesKt__FilePathComponentsKt", "kotlin/io/FilesKt__FileReadWriteKt", "kotlin/io/FilesKt__FileTreeWalkKt", "kotlin/io/FilesKt__UtilsKt"}, k = 4, mv = {2, 3, 0}, xi = 49)
/* loaded from: classes.dex */
public final class FilesKt extends FilesKt__FileReadWriteKt {
    private FilesKt() {
    }

    public static String a0(File file) {
        Intrinsics.d(file, "<this>");
        String name = file.getName();
        Intrinsics.c(name, "getName(...)");
        return StringsKt.Y1('.', name, "");
    }

    public static String b0(File file) {
        String name = file.getName();
        Intrinsics.c(name, "getName(...)");
        return StringsKt.b2(name, name);
    }

    public static byte[] c0(File file) {
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            long length = file.length();
            if (length > 2147483647L) {
                throw new OutOfMemoryError("File " + file + " is too big (" + length + " bytes) to fit in memory.");
            }
            int i10 = (int) length;
            byte[] bArr = new byte[i10];
            int i11 = i10;
            int i12 = 0;
            while (i11 > 0) {
                int read = fileInputStream.read(bArr, i12, i11);
                if (read < 0) {
                    break;
                }
                i11 -= read;
                i12 += read;
            }
            if (i11 > 0) {
                bArr = Arrays.copyOf(bArr, i12);
                Intrinsics.c(bArr, "copyOf(...)");
            } else {
                int read2 = fileInputStream.read();
                if (read2 != -1) {
                    a aVar = new a();
                    aVar.write(read2);
                    A2.k.j(fileInputStream, aVar);
                    int size = aVar.size() + i10;
                    if (size < 0) {
                        throw new OutOfMemoryError("File " + file + " is too big to fit in memory.");
                    }
                    byte[] a2 = aVar.a();
                    bArr = Arrays.copyOf(bArr, size);
                    Intrinsics.c(bArr, "copyOf(...)");
                    ArraysKt.t(i10, 0, aVar.size(), a2, bArr);
                }
            }
            fileInputStream.close();
            return bArr;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                y.A(fileInputStream, th2);
                throw th3;
            }
        }
    }

    public static File e0(File file, String relative) {
        int length;
        int D12;
        Intrinsics.d(file, "<this>");
        Intrinsics.d(relative, "relative");
        File file2 = new File(relative);
        String path = file2.getPath();
        Intrinsics.c(path, "getPath(...)");
        char c2 = File.separatorChar;
        int D13 = StringsKt.D1(path, c2, 0, 4);
        if (D13 != 0) {
            length = (D13 <= 0 || path.charAt(D13 + (-1)) != ':') ? (D13 == -1 && StringsKt.A1(path, ':')) ? path.length() : 0 : D13 + 1;
        } else if (path.length() <= 1 || path.charAt(1) != c2 || (D12 = StringsKt.D1(path, c2, 2, 4)) < 0) {
            length = 1;
        } else {
            int D14 = StringsKt.D1(path, c2, D12 + 1, 4);
            length = D14 >= 0 ? D14 + 1 : path.length();
        }
        if (length > 0) {
            return file2;
        }
        String file3 = file.toString();
        Intrinsics.c(file3, "toString(...)");
        if ((file3.length() == 0) || StringsKt.A1(file3, c2)) {
            return new File(file3 + file2);
        }
        return new File(file3 + c2 + file2);
    }

    public static void f0(File file, byte[] array) {
        Intrinsics.d(array, "array");
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            fileOutputStream.write(array);
            Unit unit = Unit.INSTANCE;
            fileOutputStream.close();
        } finally {
        }
    }

    public static void g0(File file, String text) {
        Charset charset = kotlin.text.a.f50919a;
        Intrinsics.d(text, "text");
        Intrinsics.d(charset, "charset");
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            FilesKt__FileReadWriteKt.Z(fileOutputStream, text, charset);
            Unit unit = Unit.INSTANCE;
            fileOutputStream.close();
        } finally {
        }
    }
}
