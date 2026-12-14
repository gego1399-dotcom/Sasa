package j;

import D0.j;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import i.C3623j;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class c extends b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49719a;

    public /* synthetic */ c(int i10) {
        this.f49719a = i10;
    }

    public Intent a(Context context, C3623j input) {
        Intrinsics.d(context, "context");
        Intrinsics.d(input, "input");
        if (j.g()) {
            Intent intent = new Intent("android.provider.action.PICK_IMAGES");
            intent.setType(j.e(input.f46507a));
            input.f46509c.getClass();
            intent.putExtra("android.provider.extra.PICK_IMAGES_LAUNCH_TAB", 1);
            return intent;
        }
        if (j.d(context) == null) {
            Intent intent2 = new Intent("android.intent.action.OPEN_DOCUMENT");
            intent2.setType(j.e(input.f46507a));
            if (intent2.getType() == null) {
                intent2.setType("*/*");
                intent2.putExtra("android.intent.extra.MIME_TYPES", new String[]{"image/*", "video/*"});
            }
            return intent2;
        }
        ResolveInfo d7 = j.d(context);
        if (d7 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        ActivityInfo activityInfo = d7.activityInfo;
        Intent intent3 = new Intent("androidx.activity.result.contract.action.PICK_IMAGES");
        intent3.setClassName(activityInfo.applicationInfo.packageName, activityInfo.name);
        intent3.setType(j.e(input.f46507a));
        input.f46509c.getClass();
        intent3.putExtra("androidx.activity.result.contract.extra.PICK_IMAGES_LAUNCH_TAB", 1);
        return intent3;
    }

    @Override // j.b
    public final Intent createIntent(Context context, Object obj) {
        switch (this.f49719a) {
            case 0:
                String input = (String) obj;
                Intrinsics.d(input, "input");
                Intent type = new Intent("android.intent.action.GET_CONTENT").addCategory("android.intent.category.OPENABLE").setType(input);
                Intrinsics.c(type, "setType(...)");
                return type;
            default:
                return a(context, (C3623j) obj);
        }
    }

    @Override // j.b
    public final C3899a getSynchronousResult(Context context, Object obj) {
        switch (this.f49719a) {
            case 0:
                String input = (String) obj;
                Intrinsics.d(context, "context");
                Intrinsics.d(input, "input");
                break;
            default:
                C3623j input2 = (C3623j) obj;
                Intrinsics.d(context, "context");
                Intrinsics.d(input2, "input");
                break;
        }
        return null;
    }

    @Override // j.b
    public final Object parseResult(int i10, Intent intent) {
        List arrayList;
        switch (this.f49719a) {
            case 0:
                if (i10 != -1) {
                    intent = null;
                }
                if (intent != null) {
                    return intent.getData();
                }
                return null;
            default:
                if (i10 != -1) {
                    intent = null;
                }
                if (intent == null) {
                    return null;
                }
                Uri data = intent.getData();
                if (data != null) {
                    return data;
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                Uri data2 = intent.getData();
                if (data2 != null) {
                    linkedHashSet.add(data2);
                }
                ClipData clipData = intent.getClipData();
                if (clipData == null && linkedHashSet.isEmpty()) {
                    arrayList = CollectionsKt.emptyList();
                } else {
                    if (clipData != null) {
                        int itemCount = clipData.getItemCount();
                        for (int i11 = 0; i11 < itemCount; i11++) {
                            Uri uri = clipData.getItemAt(i11).getUri();
                            if (uri != null) {
                                linkedHashSet.add(uri);
                            }
                        }
                    }
                    arrayList = new ArrayList(linkedHashSet);
                }
                return (Uri) CollectionsKt.L(arrayList);
        }
    }

    public /* synthetic */ c(boolean z5) {
        this.f49719a = 1;
    }
}
