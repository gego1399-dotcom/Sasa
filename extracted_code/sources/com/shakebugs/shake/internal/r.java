package com.shakebugs.shake.internal;

import android.app.Application;
import android.content.Context;
import android.net.Uri;
import android.webkit.MimeTypeMap;
import com.shakebugs.shake.internal.domain.models.Attachment;
import java.io.File;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    private final Application f41016a;

    /* renamed from: b, reason: collision with root package name */
    private final C2767m2 f41017b;

    /* renamed from: c, reason: collision with root package name */
    private final MimeTypeMap f41018c;

    public r(Application application, C2767m2 filesProvider) {
        Intrinsics.d(application, "application");
        Intrinsics.d(filesProvider, "filesProvider");
        this.f41016a = application;
        this.f41017b = filesProvider;
        MimeTypeMap singleton = MimeTypeMap.getSingleton();
        Intrinsics.c(singleton, "getSingleton()");
        this.f41018c = singleton;
    }

    private final File d(String str) {
        File d7 = this.f41017b.d();
        if (!d7.exists()) {
            d7.mkdir();
        }
        File file = new File(str);
        File file2 = new File(d7, file.getName());
        C2723b2.a(file, file2, false, 4, null);
        return file2;
    }

    public final Attachment a(String filePath) {
        Intrinsics.d(filePath, "filePath");
        if (!C2723b2.b(filePath)) {
            return null;
        }
        File file = new File(filePath);
        String b0 = FilesKt.b0(file);
        String a02 = FilesKt.a0(file);
        String mimeTypeFromExtension = this.f41018c.getMimeTypeFromExtension(a02);
        if (mimeTypeFromExtension == null) {
            mimeTypeFromExtension = "";
        }
        String str = mimeTypeFromExtension;
        String absolutePath = d(filePath).getAbsolutePath();
        Intrinsics.c(absolutePath, "editingFile.absolutePath");
        return new Attachment(filePath, absolutePath, b0, a02, str, null, null, null, 224, null);
    }

    public final Attachment b(String filePath) {
        Intrinsics.d(filePath, "filePath");
        if (!C2723b2.b(filePath)) {
            return null;
        }
        File file = new File(filePath);
        String b0 = FilesKt.b0(file);
        String a02 = FilesKt.a0(file);
        String mimeTypeFromExtension = this.f41018c.getMimeTypeFromExtension(a02);
        if (mimeTypeFromExtension == null) {
            mimeTypeFromExtension = "";
        }
        return new Attachment(filePath, filePath, b0, a02, mimeTypeFromExtension, null, null, null, 224, null);
    }

    public final Attachment c(String filePath) {
        Intrinsics.d(filePath, "filePath");
        if (!C2723b2.b(filePath)) {
            return null;
        }
        File file = new File(filePath);
        String b0 = FilesKt.b0(file);
        String a02 = FilesKt.a0(file);
        String mimeTypeFromExtension = this.f41018c.getMimeTypeFromExtension(a02);
        if (mimeTypeFromExtension == null) {
            mimeTypeFromExtension = "";
        }
        return new Attachment(filePath, filePath, b0, a02, mimeTypeFromExtension, null, null, null, 224, null);
    }

    private final File b(Uri uri) {
        String a2 = C2723b2.a((Context) this.f41016a, uri);
        if (a2 == null) {
            a2 = "";
        }
        File file = new File(this.f41017b.b(), a2);
        C2723b2.f40334a.a(this.f41016a, uri, file);
        String a10 = C2723b2.a(this.f41016a, uri);
        if (a10 != null && kotlin.text.p.m1(a10, "image", false)) {
            a(file);
        }
        return file;
    }

    public final Attachment a(Uri uri) {
        Intrinsics.d(uri, "uri");
        String filePath = b(uri).getAbsolutePath();
        String a2 = C2723b2.a(this.f41016a, uri);
        if (a2 == null) {
            a2 = "";
        }
        if (kotlin.text.p.m1(a2, "image", false)) {
            Intrinsics.c(filePath, "filePath");
            return a(filePath);
        }
        if (kotlin.text.p.m1(a2, "video", false)) {
            Intrinsics.c(filePath, "filePath");
            return c(filePath);
        }
        Intrinsics.c(filePath, "filePath");
        return b(filePath);
    }

    private final void a(File file) {
        try {
            AbstractC2798v.a(AbstractC2798v.a(file.getAbsolutePath(), 800, 600), file, 100);
        } catch (Exception unused) {
        }
    }
}
