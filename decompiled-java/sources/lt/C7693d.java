package lt;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: lt.d */
/* JADX INFO: loaded from: classes3.dex */
public class C7693d implements InterfaceC7692c {
    @NonNull
    /* JADX INFO: renamed from: b */
    public static Uri m31779b(@NonNull String str) {
        Uri uri = Uri.parse(str);
        return TextUtils.isEmpty(uri.getScheme()) ? uri.buildUpon().scheme("https").build() : uri;
    }

    @Override // lt.InterfaceC7692c
    /* JADX INFO: renamed from: a */
    public void mo31778a(@NonNull View view, @NonNull String str) {
        Uri uriM31779b = m31779b(str);
        Context context = view.getContext();
        Intent intent = new Intent("android.intent.action.VIEW", uriM31779b);
        intent.putExtra("com.android.browser.application_id", context.getPackageName());
        try {
            context.startActivity(intent);
        } catch (ActivityNotFoundException unused) {
            Log.w("LinkResolverDef", "Actvity was not found for the link: '" + str + "'");
        }
    }
}
