package androidx.appcompat.widget;

import R1.C0749c;
import R1.C0753e;
import R1.InterfaceC0751d;
import android.app.Activity;
import android.content.ClipData;
import android.os.Build;
import android.text.Selection;
import android.text.Spannable;
import android.view.DragEvent;
import android.view.View;
import android.widget.TextView;

/* loaded from: classes3.dex */
public abstract class G {
    public static boolean a(DragEvent dragEvent, TextView textView, Activity activity) {
        InterfaceC0751d interfaceC0751d;
        activity.requestDragAndDropPermissions(dragEvent);
        int offsetForPosition = textView.getOffsetForPosition(dragEvent.getX(), dragEvent.getY());
        textView.beginBatchEdit();
        try {
            Selection.setSelection((Spannable) textView.getText(), offsetForPosition);
            ClipData clipData = dragEvent.getClipData();
            if (Build.VERSION.SDK_INT >= 31) {
                interfaceC0751d = new C0749c(clipData, 3);
            } else {
                C0753e c0753e = new C0753e();
                c0753e.f13139b = clipData;
                c0753e.f13140c = 3;
                interfaceC0751d = c0753e;
            }
            R1.W.h(textView, interfaceC0751d.build());
            textView.endBatchEdit();
            return true;
        } catch (Throwable th2) {
            textView.endBatchEdit();
            throw th2;
        }
    }

    public static boolean b(DragEvent dragEvent, View view, Activity activity) {
        InterfaceC0751d interfaceC0751d;
        activity.requestDragAndDropPermissions(dragEvent);
        ClipData clipData = dragEvent.getClipData();
        if (Build.VERSION.SDK_INT >= 31) {
            interfaceC0751d = new C0749c(clipData, 3);
        } else {
            C0753e c0753e = new C0753e();
            c0753e.f13139b = clipData;
            c0753e.f13140c = 3;
            interfaceC0751d = c0753e;
        }
        R1.W.h(view, interfaceC0751d.build());
        return true;
    }
}
