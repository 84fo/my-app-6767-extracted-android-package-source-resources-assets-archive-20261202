package p469u4;

import android.adservices.topics.EncryptedTopic;
import android.adservices.topics.GetTopicsResponse;
import android.adservices.topics.Topic;
import android.annotation.SuppressLint;
import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: u4.h */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\t\u0010\b¨\u0006\n"}, m29992d2 = {"Lu4/h;", BuildConfig.FLAVOR, "<init>", "()V", "Landroid/adservices/topics/GetTopicsResponse;", Payload.RESPONSE, "Lu4/e;", "a", "(Landroid/adservices/topics/GetTopicsResponse;)Lu4/e;", "b", "ads-adservices_release"}, m29993k = 1, m29994mv = {1, 8, 0}, m29996xi = 48)
@SuppressLint({"ClassVerificationFailure"})
public final class C11638h {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C11638h f42683a = new C11638h();

    @NotNull
    /* JADX INFO: renamed from: a */
    public final C11635e m45138a(@NotNull GetTopicsResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
        ArrayList arrayList = new ArrayList();
        Iterator<Topic> it = response.getTopics().iterator();
        while (it.hasNext()) {
            Topic topicM45136a = C11636f.m45136a(it.next());
            arrayList.add(new C11639i(topicM45136a.getTaxonomyVersion(), topicM45136a.getModelVersion(), topicM45136a.getTopicId()));
        }
        return new C11635e(arrayList);
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final C11635e m45139b(@NotNull GetTopicsResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
        ArrayList arrayList = new ArrayList();
        Iterator<Topic> it = response.getTopics().iterator();
        while (it.hasNext()) {
            Topic topicM45136a = C11636f.m45136a(it.next());
            arrayList.add(new C11639i(topicM45136a.getTaxonomyVersion(), topicM45136a.getModelVersion(), topicM45136a.getTopicId()));
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = response.getEncryptedTopics().iterator();
        while (it2.hasNext()) {
            EncryptedTopic encryptedTopicM45137a = C11637g.m45137a(it2.next());
            byte[] encryptedTopic = encryptedTopicM45137a.getEncryptedTopic();
            Intrinsics.checkNotNullExpressionValue(encryptedTopic, "encryptedTopic.encryptedTopic");
            String keyIdentifier = encryptedTopicM45137a.getKeyIdentifier();
            Intrinsics.checkNotNullExpressionValue(keyIdentifier, "encryptedTopic.keyIdentifier");
            byte[] encapsulatedKey = encryptedTopicM45137a.getEncapsulatedKey();
            Intrinsics.checkNotNullExpressionValue(encapsulatedKey, "encryptedTopic.encapsulatedKey");
            arrayList2.add(new C11631a(encryptedTopic, keyIdentifier, encapsulatedKey));
        }
        return new C11635e(arrayList, arrayList2);
    }
}
