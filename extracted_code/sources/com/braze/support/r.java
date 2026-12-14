package com.braze.support;

import A.B;
import B5.C0180f;
import Rh.C;
import c6.C1595h;
import c6.C1596i;
import com.braze.enums.inappmessage.MessageType;
import com.braze.models.inappmessage.InAppMessageBase;
import com.braze.models.inappmessage.InAppMessageControl;
import com.braze.models.inappmessage.InAppMessageFull;
import com.braze.models.inappmessage.InAppMessageHtml;
import com.braze.models.inappmessage.InAppMessageHtmlFull;
import com.braze.models.inappmessage.InAppMessageModal;
import com.braze.models.inappmessage.InAppMessageSlideup;
import com.braze.support.BrazeLogger;
import java.util.Locale;
import java.util.NoSuchElementException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public abstract class r {

    /* renamed from: a, reason: collision with root package name */
    public static final String f25350a = BrazeLogger.INSTANCE.getBrazeLogTag("InAppMessageModelUtils");

    public static final InAppMessageBase a(JSONObject inAppMessageJson, com.braze.managers.r brazeManager) {
        InAppMessageBase inAppMessageFull;
        String upperCase;
        Intrinsics.d(inAppMessageJson, "inAppMessageJson");
        Intrinsics.d(brazeManager, "brazeManager");
        try {
            if (inAppMessageJson.optBoolean("is_control", false)) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, f25350a, BrazeLogger.Priority.f25325D, (Throwable) null, false, (Function0) new C1595h(1), 12, (Object) null);
                return new InAppMessageControl(inAppMessageJson, brazeManager);
            }
            try {
                String string = inAppMessageJson.getString("type");
                Intrinsics.c(string, "getString(...)");
                Locale US = Locale.US;
                Intrinsics.c(US, "US");
                upperCase = string.toUpperCase(US);
                Intrinsics.c(upperCase, "toUpperCase(...)");
            } catch (Exception unused) {
                r5 = null;
            }
            for (MessageType messageType : MessageType.values()) {
                if (Intrinsics.areEqual(messageType.name(), upperCase)) {
                    if (messageType == null) {
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, f25350a, BrazeLogger.Priority.f25327I, (Throwable) null, false, (Function0) new C0180f(inAppMessageJson, 14), 12, (Object) null);
                        return null;
                    }
                    int i10 = q.f25349a[messageType.ordinal()];
                    if (i10 == 1) {
                        inAppMessageFull = new InAppMessageFull(inAppMessageJson, brazeManager);
                    } else if (i10 == 2) {
                        inAppMessageFull = new InAppMessageModal(inAppMessageJson, brazeManager);
                    } else if (i10 == 3) {
                        inAppMessageFull = new InAppMessageSlideup(inAppMessageJson, brazeManager);
                    } else if (i10 == 4) {
                        inAppMessageFull = new InAppMessageHtmlFull(inAppMessageJson, brazeManager);
                    } else {
                        if (i10 != 5) {
                            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, f25350a, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new C0180f(inAppMessageJson, 15), 12, (Object) null);
                            return null;
                        }
                        inAppMessageFull = new InAppMessageHtml(inAppMessageJson, brazeManager);
                    }
                    return inAppMessageFull;
                }
            }
            throw new NoSuchElementException("Array contains no element matching the predicate.");
        } catch (Exception e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, f25350a, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new C0180f(inAppMessageJson, 16), 8, (Object) null);
            return null;
        }
    }

    public static final String b() {
        return "In-app message string was blank.";
    }

    public static final String c(JSONObject jSONObject) {
        return B.m("Failed to deserialize the in-app message: ", JsonUtils.getPrettyPrintedString(jSONObject), ". Returning null.");
    }

    public static final String b(JSONObject jSONObject) {
        return C.p("Unknown in-app message type. Returning null: ", JsonUtils.getPrettyPrintedString(jSONObject));
    }

    public static final InAppMessageBase a(String inAppMessageJsonString, com.braze.managers.r brazeManager) {
        Intrinsics.d(inAppMessageJsonString, "inAppMessageJsonString");
        Intrinsics.d(brazeManager, "brazeManager");
        if (StringsKt.G1(inAppMessageJsonString)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, f25350a, BrazeLogger.Priority.f25327I, (Throwable) null, false, (Function0) new C1595h(0), 12, (Object) null);
            return null;
        }
        try {
            return a(new JSONObject(inAppMessageJsonString), brazeManager);
        } catch (Exception e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, f25350a, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new C1596i(inAppMessageJsonString, 0), 8, (Object) null);
            return null;
        }
    }

    public static final String a(String str) {
        return C.p("Failed to deserialize the in-app message string: ", str);
    }

    public static final String a() {
        return "Deserializing control in-app message.";
    }

    public static final String a(JSONObject jSONObject) {
        return C.p("In-app message type was unknown for in-app message: ", JsonUtils.getPrettyPrintedString(jSONObject));
    }
}
