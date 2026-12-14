package pi;

import A.B;
import Fi.v;
import P4.y;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.util.Log;
import android.webkit.MimeTypeMap;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.annotation.Annotation;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;
import r4.InterfaceC4698d;
import ug.y0;
import uk.e0;
import wk.C5127f;
import wl.AbstractC5155i0;
import xl.AbstractC5236d;
import xl.InterfaceC5242j;

/* renamed from: pi.j, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC4599j {
    public static final void a(sl.i iVar, sl.i iVar2, String str) {
        if (iVar instanceof sl.f) {
            SerialDescriptor descriptor = iVar2.getDescriptor();
            Intrinsics.d(descriptor, "<this>");
            if (AbstractC5155i0.b(descriptor).contains(str)) {
                StringBuilder p10 = j0.f.p("Sealed class '", iVar2.getDescriptor().h(), "' cannot be serialized as base class '", ((sl.f) iVar).getDescriptor().h(), "' because it has property name that conflicts with JSON class discriminator '");
                p10.append(str);
                p10.append("'. You can either change class discriminator in JsonConfiguration, rename property with @SerialName annotation or fall back to array polymorphism");
                throw new IllegalStateException(p10.toString().toString());
            }
        }
    }

    public static void b(InterfaceC4698d interfaceC4698d, Object[] objArr) {
        if (objArr == null) {
            return;
        }
        int length = objArr.length;
        int i10 = 0;
        while (i10 < length) {
            Object obj = objArr[i10];
            i10++;
            if (obj == null) {
                interfaceC4698d.t(i10);
            } else if (obj instanceof byte[]) {
                interfaceC4698d.s(i10, (byte[]) obj);
            } else if (obj instanceof Float) {
                interfaceC4698d.Q(i10, ((Number) obj).floatValue());
            } else if (obj instanceof Double) {
                interfaceC4698d.Q(i10, ((Number) obj).doubleValue());
            } else if (obj instanceof Long) {
                interfaceC4698d.r(i10, ((Number) obj).longValue());
            } else if (obj instanceof Integer) {
                interfaceC4698d.r(i10, ((Number) obj).intValue());
            } else if (obj instanceof Short) {
                interfaceC4698d.r(i10, ((Number) obj).shortValue());
            } else if (obj instanceof Byte) {
                interfaceC4698d.r(i10, ((Number) obj).byteValue());
            } else if (obj instanceof String) {
                interfaceC4698d.Z0(i10, (String) obj);
            } else {
                if (!(obj instanceof Boolean)) {
                    throw new IllegalArgumentException("Cannot bind " + obj + " at index " + i10 + " Supported types: Null, ByteArray, Float, Double, Long, Int, Short, Byte, String");
                }
                interfaceC4698d.r(i10, ((Boolean) obj).booleanValue() ? 1L : 0L);
            }
        }
    }

    public static final void c(Long l10, long j10, v method) {
        Intrinsics.d(method, "method");
        if (l10 == null || l10.longValue() < 0) {
            return;
        }
        v vVar = v.f5243b;
        if (Intrinsics.areEqual(method, v.f5245d) || l10.longValue() == j10) {
            return;
        }
        throw new IllegalStateException(("Content-Length mismatch: expected " + l10 + " bytes, but received " + j10 + " bytes").toString());
    }

    public static final void d(y kind) {
        Intrinsics.d(kind, "kind");
        if (kind instanceof ul.j) {
            throw new IllegalStateException("Enums cannot be serialized polymorphically with 'type' parameter. You can use 'JsonBuilder.useArrayPolymorphism' instead");
        }
        if (kind instanceof ul.g) {
            throw new IllegalStateException("Primitives cannot be serialized polymorphically with 'type' parameter. You can use 'JsonBuilder.useArrayPolymorphism' instead");
        }
        if (kind instanceof ul.d) {
            throw new IllegalStateException("Actual serializer for polymorphic cannot be polymorphic itself");
        }
    }

    public static final String e(SerialDescriptor serialDescriptor, AbstractC5236d json) {
        Intrinsics.d(serialDescriptor, "<this>");
        Intrinsics.d(json, "json");
        for (Annotation annotation : serialDescriptor.getAnnotations()) {
            if (annotation instanceof InterfaceC5242j) {
                return ((InterfaceC5242j) annotation).discriminator();
            }
        }
        return json.f57786a.f57809h;
    }

    public static boolean f(Context context) {
        try {
            n(new File(context.getCacheDir() + "/file_picker/"));
            return true;
        } catch (Exception e10) {
            Log.e("FilePickerUtils", "There was an error while clearing cached files: " + e10.toString());
            return false;
        }
    }

    public static Uri g(Uri uri, int i10, Context context) {
        try {
            InputStream openInputStream = context.getContentResolver().openInputStream(uri);
            try {
                File createTempFile = File.createTempFile(B.m("JPEG_", new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date()), "_"), ".jpg", Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES));
                Bitmap decodeStream = BitmapFactory.decodeStream(openInputStream);
                FileOutputStream fileOutputStream = new FileOutputStream(createTempFile);
                decodeStream.compress(Bitmap.CompressFormat.JPEG, i10, fileOutputStream);
                fileOutputStream.flush();
                fileOutputStream.close();
                Uri fromFile = Uri.fromFile(createTempFile);
                if (openInputStream != null) {
                    openInputStream.close();
                }
                return fromFile;
            } finally {
            }
        } catch (FileNotFoundException e10) {
            throw new RuntimeException(e10);
        } catch (IOException e11) {
            throw new RuntimeException(e11);
        }
    }

    public static C5127f h(e0 table) {
        Intrinsics.d(table, "table");
        if (table.f56249b.size() == 0) {
            return C5127f.f57126a;
        }
        Intrinsics.c(table.f56249b, "table.requirementList");
        return new C5127f();
    }

    public static y0 i(List list) {
        Object obj = list.get(0);
        Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.Long");
        long longValue = ((Long) obj).longValue();
        Object obj2 = list.get(1);
        Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.ByteArray");
        return new y0(longValue, (byte[]) obj2);
    }

    public static String j(Class cls, Object obj) {
        if (Build.VERSION.SDK_INT < 30) {
            return (String) cls.getMethod("getPath", null).invoke(obj, null);
        }
        File file = (File) cls.getMethod("getDirectory", null).invoke(obj, null);
        if (file != null) {
            return file.getPath();
        }
        return null;
    }

    public static String k(Context context, Uri uri) {
        Uri uri2;
        int lastIndexOf;
        String str = null;
        try {
            if (uri.getScheme().equals(RemoteMessageConst.Notification.CONTENT)) {
                uri2 = uri;
                Cursor query = context.getContentResolver().query(uri2, new String[]{"_display_name"}, null, null, null);
                if (query != null) {
                    try {
                        if (query.moveToFirst()) {
                            str = query.getString(query.getColumnIndexOrThrow("_display_name"));
                        }
                    } catch (Throwable th2) {
                        query.close();
                        throw th2;
                    }
                }
                query.close();
            } else {
                uri2 = uri;
            }
            return (str != null || (lastIndexOf = (str = uri2.getPath()).lastIndexOf(47)) == -1) ? str : str.substring(lastIndexOf + 1);
        } catch (Exception e10) {
            Log.e("FilePickerUtils", "Failed to handle file name: " + e10.toString());
            return str;
        }
    }

    public static String[] l(ArrayList arrayList) {
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension((String) arrayList.get(i10));
            if (mimeTypeFromExtension == null) {
                Log.w("FilePickerUtils", "Custom file type " + ((String) arrayList.get(i10)) + " is unsupported and will be ignored.");
            } else {
                arrayList2.add(mimeTypeFromExtension);
            }
        }
        arrayList2.toString();
        return (String[]) arrayList2.toArray(new String[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00fe A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00e3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r11v28 */
    /* JADX WARN: Type inference failed for: r11v29 */
    /* JADX WARN: Type inference failed for: r11v30 */
    /* JADX WARN: Type inference failed for: r11v31 */
    /* JADX WARN: Type inference failed for: r11v7, types: [java.io.InputStream] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static tg.C4883a m(android.content.Context r11, android.net.Uri r12, boolean r13) {
        /*
            Method dump skipped, instructions count: 459
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: pi.AbstractC4599j.m(android.content.Context, android.net.Uri, boolean):tg.a");
    }

    public static void n(File file) {
        if (file == null || !file.exists()) {
            return;
        }
        if (file.isDirectory()) {
            for (File file2 : file.listFiles()) {
                n(file2);
            }
        }
        file.delete();
    }
}
