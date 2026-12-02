package p355p2;

import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.core.google.shortcuts.TrampolineActivity;
import java.io.IOException;
import java.nio.charset.Charset;
import java.security.GeneralSecurityException;
import p559xe.C12834a;
import p620ze.C13837n;
import p620ze.C13839p;
import re.C10701p;
import re.InterfaceC10708w;

/* JADX INFO: renamed from: p2.a */
/* JADX INFO: loaded from: classes.dex */
public class C9887a {
    @NonNull
    /* JADX INFO: renamed from: a */
    public static String m39456a(@NonNull Context context, @NonNull Intent intent, C10701p c10701p) {
        String uri = intent.toUri(1);
        if (c10701p == null) {
            return uri;
        }
        try {
            String strEncodeToString = Base64.encodeToString(((InterfaceC10708w) c10701p.m42160p(InterfaceC10708w.class)).mo504b(uri.getBytes(Charset.forName("UTF-8"))), 0);
            Intent intent2 = new Intent(context, (Class<?>) TrampolineActivity.class);
            intent2.setPackage(context.getPackageName());
            intent2.setAction("androidx.core.content.pm.SHORTCUT_LISTENER");
            intent2.putExtra("shortcutUrl", uri);
            intent2.putExtra("shortcutTag", strEncodeToString);
            return intent2.toUri(1);
        } catch (GeneralSecurityException e10) {
            Log.e("ShortcutUtils", "failed to generate tag for shortcut.", e10);
            return uri;
        }
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public static String m39457b(@NonNull Context context, @NonNull String str) {
        Intent intent = new Intent(context, (Class<?>) TrampolineActivity.class);
        intent.setAction("androidx.core.content.pm.SHORTCUT_LISTENER");
        intent.putExtra("id", str);
        return intent.toUri(1);
    }

    /* JADX INFO: renamed from: c */
    public static C10701p m39458c(@NonNull Context context) {
        try {
            C13839p.m52415c();
            return new C12834a.b().m49146n(context, "core-google-shortcuts.TINK_KEYSET", "core-google-shortcuts.PREF_FILE_NAME").m49144l(C13837n.m52398c()).m49145m(String.format("android-keystore://%s", "core-google-shortcuts.MASTER_KEY")).m49139f().m49132e();
        } catch (IOException | GeneralSecurityException e10) {
            Log.e("ShortcutUtils", "could not get or create keyset handle.", e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public static boolean m39459d(@NonNull String str) {
        return str.startsWith("actions.intent.");
    }
}
