package p329o9;

import android.content.Context;
import android.content.res.Resources;
import androidx.annotation.NonNull;
import com.withpersona.sdk2.inquiry.network.dto.InquiryField;
import p242k9.C7058l;

/* JADX INFO: renamed from: o9.v */
/* JADX INFO: loaded from: classes.dex */
public class C9186v {

    /* JADX INFO: renamed from: a */
    public final Resources f34963a;

    /* JADX INFO: renamed from: b */
    public final String f34964b;

    public C9186v(@NonNull Context context) {
        C9177s.m37507l(context);
        Resources resources = context.getResources();
        this.f34963a = resources;
        this.f34964b = resources.getResourcePackageName(C7058l.f27762a);
    }

    /* JADX INFO: renamed from: a */
    public String m37532a(@NonNull String str) {
        String str2 = this.f34964b;
        Resources resources = this.f34963a;
        int identifier = resources.getIdentifier(str, InquiryField.StringField.TYPE, str2);
        if (identifier == 0) {
            return null;
        }
        return resources.getString(identifier);
    }
}
