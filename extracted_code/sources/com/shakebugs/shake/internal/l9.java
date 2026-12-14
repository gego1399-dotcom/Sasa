package com.shakebugs.shake.internal;

import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import androidx.lifecycle.AbstractC1327a;
import com.shakebugs.shake.internal.domain.models.Attachment;
import java.io.File;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class l9 extends AbstractC1327a {

    /* renamed from: a, reason: collision with root package name */
    private final androidx.lifecycle.J f40818a;

    /* renamed from: b, reason: collision with root package name */
    private final androidx.lifecycle.J f40819b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l9(Application application) {
        super(application);
        Intrinsics.d(application, "application");
        this.f40818a = new androidx.lifecycle.J();
        this.f40819b = new androidx.lifecycle.J();
        c();
    }

    private final void c() {
        int a2 = a6.a((Context) getApplication(), "selected_color", -1);
        if (a2 == -1) {
            a2 = 0;
        }
        this.f40819b.setValue(Integer.valueOf(a2));
    }

    public final androidx.lifecycle.J a() {
        return this.f40818a;
    }

    public final androidx.lifecycle.J b() {
        return this.f40819b;
    }

    public final void a(Attachment attachment) {
        this.f40818a.setValue(attachment);
    }

    public final void a(ArrayList drawings, ArrayList blurs) {
        Intrinsics.d(drawings, "drawings");
        Intrinsics.d(blurs, "blurs");
        Attachment attachment = (Attachment) this.f40818a.getValue();
        if (attachment != null) {
            attachment.setDrawings(drawings);
        }
        if (attachment == null) {
            return;
        }
        attachment.setBlurs(blurs);
    }

    public final void a(Bitmap bitmap) {
        Attachment attachment = (Attachment) this.f40818a.getValue();
        String editingFile = attachment != null ? attachment.getEditingFile() : null;
        if (editingFile == null || bitmap == null) {
            return;
        }
        AbstractC2798v.a(bitmap, new File(editingFile), 100);
    }

    public final void a(int i10) {
        a6.b(getApplication(), "selected_color", i10);
    }
}
