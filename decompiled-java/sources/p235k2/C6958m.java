package p235k2;

import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;
import com.withpersona.sdk2.inquiry.network.dto.InquiryField;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.Title;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: renamed from: k2.m */
/* JADX INFO: loaded from: classes.dex */
public class C6958m {

    /* JADX INFO: renamed from: a */
    public static final Object f27519a = new Object();

    /* JADX INFO: renamed from: b */
    public static final Object f27520b = new Object();

    /* JADX INFO: renamed from: a */
    public static Bundle m29299a(C6956k.a aVar) {
        Bundle bundle = new Bundle();
        IconCompat iconCompatM29161d = aVar.m29161d();
        bundle.putInt("icon", iconCompatM29161d != null ? iconCompatM29161d.m1936g() : 0);
        bundle.putCharSequence(Title.type, aVar.m29165h());
        bundle.putParcelable("actionIntent", aVar.m29158a());
        Bundle bundle2 = aVar.m29160c() != null ? new Bundle(aVar.m29160c()) : new Bundle();
        bundle2.putBoolean("android.support.allowGeneratedReplies", aVar.m29159b());
        bundle.putBundle("extras", bundle2);
        bundle.putParcelableArray("remoteInputs", m29301c(aVar.m29162e()));
        bundle.putBoolean("showsUserInterface", aVar.m29164g());
        bundle.putInt("semanticAction", aVar.m29163f());
        return bundle;
    }

    /* JADX INFO: renamed from: b */
    public static Bundle m29300b(C6965t c6965t) {
        Bundle bundle = new Bundle();
        bundle.putString("resultKey", c6965t.m29371i());
        bundle.putCharSequence("label", c6965t.m29370h());
        bundle.putCharSequenceArray(InquiryField.ChoicesField.TYPE, c6965t.m29367e());
        bundle.putBoolean("allowFreeFormInput", c6965t.m29365c());
        bundle.putBundle("extras", c6965t.m29369g());
        Set<String> setM29366d = c6965t.m29366d();
        if (setM29366d != null && !setM29366d.isEmpty()) {
            ArrayList<String> arrayList = new ArrayList<>(setM29366d.size());
            Iterator<String> it = setM29366d.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
            bundle.putStringArrayList("allowedDataTypes", arrayList);
        }
        return bundle;
    }

    /* JADX INFO: renamed from: c */
    public static Bundle[] m29301c(C6965t[] c6965tArr) {
        if (c6965tArr == null) {
            return null;
        }
        Bundle[] bundleArr = new Bundle[c6965tArr.length];
        for (int i10 = 0; i10 < c6965tArr.length; i10++) {
            bundleArr[i10] = m29300b(c6965tArr[i10]);
        }
        return bundleArr;
    }
}
