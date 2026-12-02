package pk;

import android.text.SpannableStringBuilder;
import android.text.method.LinkMovementMethod;
import android.widget.TextView;
import java.util.ArrayList;
import p340ok.C9721q;

/* JADX INFO: renamed from: pk.b */
/* JADX INFO: loaded from: classes2.dex */
public class C10059b {
    /* JADX INFO: renamed from: a */
    public static SpannableStringBuilder m40152a(SpannableStringBuilder spannableStringBuilder, String str, AbstractC10058a... abstractC10058aArr) {
        ArrayList arrayList = new ArrayList();
        for (AbstractC10058a abstractC10058a : abstractC10058aArr) {
            try {
                if (str.contains(abstractC10058a.m40149a())) {
                    int iM40151c = abstractC10058a.m40151c();
                    int iM40150b = abstractC10058a.m40150b();
                    arrayList.add(abstractC10058a);
                    if (!m40154c(arrayList, str, iM40151c, iM40150b)) {
                        spannableStringBuilder.setSpan(abstractC10058a, iM40151c, iM40150b, 33);
                    }
                }
            } catch (NullPointerException e10) {
                C9721q.m38944d("NullPointer Exception in generateClickableString(): " + e10.getMessage());
            }
        }
        return spannableStringBuilder;
    }

    /* JADX INFO: renamed from: b */
    public static void m40153b(TextView textView, String str, AbstractC10058a... abstractC10058aArr) {
        textView.setText(m40152a(new SpannableStringBuilder(str), str, abstractC10058aArr));
        textView.setMovementMethod(LinkMovementMethod.getInstance());
    }

    /* JADX INFO: renamed from: c */
    public static boolean m40154c(ArrayList<AbstractC10058a> arrayList, String str, int i10, int i11) {
        for (int i12 = 0; i12 < arrayList.size() - 1; i12++) {
            arrayList.get(i12).m40149a();
            int iM40151c = arrayList.get(i12).m40151c();
            int iM40150b = arrayList.get(i12).m40150b();
            if ((i10 >= iM40151c && i10 <= iM40150b) || (i11 >= iM40151c && i11 <= iM40150b)) {
                return true;
            }
        }
        return false;
    }
}
