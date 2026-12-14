package com.google.android.gms.common.internal;

import A.B;
import Rh.C;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;

/* loaded from: classes3.dex */
public class ViewUtils {
    private ViewUtils() {
    }

    public static String getXmlAttributeString(String str, String str2, Context context, AttributeSet attributeSet, boolean z5, boolean z6, String str3) {
        String attributeValue = attributeSet == null ? null : attributeSet.getAttributeValue(str, str2);
        if (attributeValue != null && attributeValue.startsWith("@string/") && z5) {
            String substring = attributeValue.substring(8);
            String packageName = context.getPackageName();
            TypedValue typedValue = new TypedValue();
            try {
                Resources resources = context.getResources();
                StringBuilder sb2 = new StringBuilder(String.valueOf(packageName).length() + 8 + String.valueOf(substring).length());
                sb2.append(packageName);
                sb2.append(":string/");
                sb2.append(substring);
                resources.getValue(sb2.toString(), typedValue, true);
            } catch (Resources.NotFoundException unused) {
                Log.w(str3, B.r(new StringBuilder(C.f(30, str2) + attributeValue.length()), "Could not find resource for ", str2, ": ", attributeValue));
            }
            CharSequence charSequence = typedValue.string;
            if (charSequence != null) {
                attributeValue = charSequence.toString();
            } else {
                String obj = typedValue.toString();
                Log.w(str3, B.r(new StringBuilder(C.f(28, str2) + obj.length()), "Resource ", str2, " was not a string: ", obj));
            }
        }
        if (z6 && attributeValue == null) {
            StringBuilder sb3 = new StringBuilder(String.valueOf(str2).length() + 33);
            sb3.append("Required XML attribute \"");
            sb3.append(str2);
            sb3.append("\" missing");
            Log.w(str3, sb3.toString());
        }
        return attributeValue;
    }
}
