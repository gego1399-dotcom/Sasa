package com.shakebugs.shake.ui.permissions;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.media.projection.MediaProjectionManager;
import android.os.Bundle;
import com.shakebugs.shake.internal.a7;
import com.shakebugs.shake.internal.e7;
import com.shakebugs.shake.internal.t7;
import com.shakebugs.shake.internal.w5;

/* loaded from: classes4.dex */
public class RequestPermissionActivity extends Activity {

    /* renamed from: a, reason: collision with root package name */
    private String f41522a = "";

    /* renamed from: b, reason: collision with root package name */
    private int f41523b;

    public static Intent a(Context context, int i10) {
        Intent intent = new Intent(context, (Class<?>) RequestPermissionActivity.class);
        intent.putExtra("PERMISSION_TYPE", "PERMISSION_TYPE_SCREEN_RECORDING");
        intent.putExtra("RECORDING_TYPE", i10);
        return intent;
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(0, 0);
    }

    @Override // android.app.Activity
    public void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        if (i10 == 300) {
            a7 F5 = t7.F();
            if (F5 == null) {
                return;
            }
            e7 e7Var = new e7();
            if (i11 == -1) {
                e7Var.a(true);
                e7Var.b(true);
                e7Var.a(intent);
                e7Var.a(i11);
            } else if (i11 == 0) {
                e7Var.a(true);
                e7Var.b(false);
                e7Var.a((Intent) null);
                e7Var.a(0);
            }
            if (this.f41523b == 0) {
                F5.a(e7Var);
            } else {
                F5.b(e7Var);
            }
        }
        finish();
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        overridePendingTransition(0, 0);
        super.onCreate(bundle);
        Intent intent = getIntent();
        if (intent == null || bundle != null) {
            return;
        }
        String stringExtra = intent.getStringExtra("PERMISSION_TYPE");
        if (stringExtra != null && stringExtra.equals("PERMISSION_TYPE_SCREEN_RECORDING")) {
            this.f41523b = intent.getIntExtra("RECORDING_TYPE", 0);
            a();
        }
        if (stringExtra == null || !stringExtra.equals("PERMISSION_TYPE_OTHER")) {
            return;
        }
        String stringExtra2 = intent.getStringExtra("PERMISSION_NAME");
        this.f41522a = stringExtra2;
        if (stringExtra2 != null) {
            a(stringExtra2);
        }
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i10, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i10, strArr, iArr);
        if (i10 == 301) {
            w5.a(this.f41522a, "PERMISSION_REQUESTED_ANSWERED");
        }
        finish();
    }

    public static Intent a(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) RequestPermissionActivity.class);
        intent.putExtra("PERMISSION_TYPE", "PERMISSION_TYPE_OTHER");
        intent.putExtra("PERMISSION_NAME", str);
        return intent;
    }

    private void a(String str) {
        if (w5.a(str)) {
            return;
        }
        requestPermissions(new String[]{str}, 301);
    }

    private void a() {
        startActivityForResult(((MediaProjectionManager) getSystemService("media_projection")).createScreenCaptureIntent(), 300);
    }
}
