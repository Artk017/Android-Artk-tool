package com.tencent.mm.repairer.config.msgsend;

import aj5.i;
import com.tencent.mm.repairer.group.RepairerGroupMsgSend;
import com.tencent.mm.sdk.platformtools.z;
import kotlin.Metadata;
import pk5.c;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/msgsend/RepairerConfigRevokeMsgUseNewXmlAndFold;", "Laj5/i;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
public final class RepairerConfigRevokeMsgUseNewXmlAndFold extends i {
    @Override // aj5.e
    public Object c() {
        int i17 = z.f238717h;
        return Integer.valueOf(((i17 == 788529167 || i17 == 788529166) || c.a()) ? 1 : 0);
    }

    @Override // aj5.e
    public String e() {
        return "clicfg_revoke_msg_use_new_xml_and_fold";
    }

    @Override // aj5.h
    public String getKey() {
        return "RepairerConfig_RevokeMsgUseNewXmlAndFold";
    }

    @Override // aj5.h
    public String getName() {
        return "是否支持撤回消息折叠功能(并使用newXml)";
    }

    @Override // aj5.h
    public Class getParentGroup() {
        return RepairerGroupMsgSend.class;
    }
}
