package com.heytap.cdo.splash.domain.dto.v4;

import com.heytap.cdo.common.domain.dto.ad.AdInfoDto;
import com.heytap.cdo.common.domain.dto.ad.ContractAdInfoDto;
import com.heytap.cdo.common.domain.dto.ad.DisplayAdInfoDto;
import com.heytap.cdo.osp.domain.ods.Type;
import io.protostuff.Tag;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class SplashDtoV4 {

    @Tag(8)
    private AdInfoDtoV4 adInfo;

    @Tag(11)
    private int adType;

    @Tag(12)
    private AdInfoDto commonAdInfoDto;

    @Tag(6)
    private List<ComponentDtoV4> components;

    @Tag(4)
    private long contentId;

    @Tag(5)
    private String contentType;

    @Tag(14)
    private ContractAdInfoDto contractAdInfoDto;

    @Tag(13)
    private DisplayAdInfoDto displayAdInfoDto;

    @Tag(3)
    private long endTime;

    @Tag(9)
    private Map<String, Object> ext;

    @Tag(1)
    private long id;

    @Tag(7)
    private String jumpUrl;

    @Tag(2)
    private long startTime;

    @Tag(10)
    private Map<String, String> stat;

    protected boolean canEqual(final Object other) {
        return other instanceof SplashDtoV4;
    }

    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof SplashDtoV4)) {
            return false;
        }
        SplashDtoV4 splashDtoV4 = (SplashDtoV4) o;
        if (!splashDtoV4.canEqual(this) || getId() != splashDtoV4.getId() || getStartTime() != splashDtoV4.getStartTime() || getEndTime() != splashDtoV4.getEndTime() || getContentId() != splashDtoV4.getContentId()) {
            return false;
        }
        String contentType = getContentType();
        String contentType2 = splashDtoV4.getContentType();
        if (contentType != null ? !contentType.equals(contentType2) : contentType2 != null) {
            return false;
        }
        List<ComponentDtoV4> components = getComponents();
        List<ComponentDtoV4> components2 = splashDtoV4.getComponents();
        if (components != null ? !components.equals(components2) : components2 != null) {
            return false;
        }
        String jumpUrl = getJumpUrl();
        String jumpUrl2 = splashDtoV4.getJumpUrl();
        if (jumpUrl != null ? !jumpUrl.equals(jumpUrl2) : jumpUrl2 != null) {
            return false;
        }
        AdInfoDtoV4 adInfo = getAdInfo();
        AdInfoDtoV4 adInfo2 = splashDtoV4.getAdInfo();
        if (adInfo != null ? !adInfo.equals(adInfo2) : adInfo2 != null) {
            return false;
        }
        Map<String, Object> ext = getExt();
        Map<String, Object> ext2 = splashDtoV4.getExt();
        if (ext != null ? !ext.equals(ext2) : ext2 != null) {
            return false;
        }
        Map<String, String> stat = getStat();
        Map<String, String> stat2 = splashDtoV4.getStat();
        if (stat != null ? !stat.equals(stat2) : stat2 != null) {
            return false;
        }
        if (getAdType() != splashDtoV4.getAdType()) {
            return false;
        }
        AdInfoDto commonAdInfoDto = getCommonAdInfoDto();
        AdInfoDto commonAdInfoDto2 = splashDtoV4.getCommonAdInfoDto();
        if (commonAdInfoDto != null ? !commonAdInfoDto.equals(commonAdInfoDto2) : commonAdInfoDto2 != null) {
            return false;
        }
        DisplayAdInfoDto displayAdInfoDto = getDisplayAdInfoDto();
        DisplayAdInfoDto displayAdInfoDto2 = splashDtoV4.getDisplayAdInfoDto();
        if (displayAdInfoDto != null ? !displayAdInfoDto.equals(displayAdInfoDto2) : displayAdInfoDto2 != null) {
            return false;
        }
        ContractAdInfoDto contractAdInfoDto = getContractAdInfoDto();
        ContractAdInfoDto contractAdInfoDto2 = splashDtoV4.getContractAdInfoDto();
        return contractAdInfoDto != null ? contractAdInfoDto.equals(contractAdInfoDto2) : contractAdInfoDto2 == null;
    }

    public AdInfoDtoV4 getAdInfo() {
        return this.adInfo;
    }

    public int getAdType() {
        return this.adType;
    }

    public AdInfoDto getCommonAdInfoDto() {
        return this.commonAdInfoDto;
    }

    public List<ComponentDtoV4> getComponents() {
        return this.components;
    }

    public long getContentId() {
        return this.contentId;
    }

    public String getContentType() {
        return this.contentType;
    }

    public ContractAdInfoDto getContractAdInfoDto() {
        return this.contractAdInfoDto;
    }

    public DisplayAdInfoDto getDisplayAdInfoDto() {
        return this.displayAdInfoDto;
    }

    public long getEndTime() {
        return this.endTime;
    }

    public Map<String, Object> getExt() {
        return this.ext;
    }

    public long getId() {
        return this.id;
    }

    public String getJumpUrl() {
        return this.jumpUrl;
    }

    public String getOdsId() {
        Map<String, String> map = this.stat;
        return map != null ? map.get("ods_id") : "";
    }

    public String getRequestId() {
        Map<String, String> map = this.stat;
        return map != null ? map.get("requestId") : "";
    }

    public long getStartTime() {
        return this.startTime;
    }

    public Map<String, String> getStat() {
        return this.stat;
    }

    public int hashCode() {
        long id = getId();
        long startTime = getStartTime();
        int i = ((((int) (id ^ (id >>> 32))) + 59) * 59) + ((int) (startTime ^ (startTime >>> 32)));
        long endTime = getEndTime();
        int i2 = (i * 59) + ((int) (endTime ^ (endTime >>> 32)));
        long contentId = getContentId();
        String contentType = getContentType();
        int iHashCode = (((i2 * 59) + ((int) (contentId ^ (contentId >>> 32)))) * 59) + (contentType == null ? 43 : contentType.hashCode());
        List<ComponentDtoV4> components = getComponents();
        int iHashCode2 = (iHashCode * 59) + (components == null ? 43 : components.hashCode());
        String jumpUrl = getJumpUrl();
        int iHashCode3 = (iHashCode2 * 59) + (jumpUrl == null ? 43 : jumpUrl.hashCode());
        AdInfoDtoV4 adInfo = getAdInfo();
        int iHashCode4 = (iHashCode3 * 59) + (adInfo == null ? 43 : adInfo.hashCode());
        Map<String, Object> ext = getExt();
        int iHashCode5 = (iHashCode4 * 59) + (ext == null ? 43 : ext.hashCode());
        Map<String, String> stat = getStat();
        int iHashCode6 = (((iHashCode5 * 59) + (stat == null ? 43 : stat.hashCode())) * 59) + getAdType();
        AdInfoDto commonAdInfoDto = getCommonAdInfoDto();
        int iHashCode7 = (iHashCode6 * 59) + (commonAdInfoDto == null ? 43 : commonAdInfoDto.hashCode());
        DisplayAdInfoDto displayAdInfoDto = getDisplayAdInfoDto();
        int iHashCode8 = (iHashCode7 * 59) + (displayAdInfoDto == null ? 43 : displayAdInfoDto.hashCode());
        ContractAdInfoDto contractAdInfoDto = getContractAdInfoDto();
        return (iHashCode8 * 59) + (contractAdInfoDto != null ? contractAdInfoDto.hashCode() : 43);
    }

    public boolean isDisplayAd() {
        return this.adType == 1;
    }

    public boolean isEmptySplash() {
        return "empty_splash".equals(this.contentType);
    }

    public boolean isMedia() {
        String str = this.contentType;
        return str != null && str.startsWith(Type.MEDIA);
    }

    public void putAdType() {
        putStat("adType", String.valueOf(this.adType));
    }

    public void putExtData(String key, Object value) {
        if (this.ext == null) {
            this.ext = new HashMap();
        }
        this.ext.put(key, value);
    }

    public void putStat(String key, String value) {
        if (this.stat == null) {
            this.stat = new HashMap();
        }
        this.stat.put(key, value);
    }

    public void putStatData(String key, String value) {
        if (this.stat == null) {
            this.stat = new HashMap();
        }
        this.stat.put(key, value);
    }

    public void setAdInfo(final AdInfoDtoV4 adInfo) {
        this.adInfo = adInfo;
    }

    public void setAdType(final int adType) {
        this.adType = adType;
    }

    public void setCommonAdInfoDto(final AdInfoDto commonAdInfoDto) {
        this.commonAdInfoDto = commonAdInfoDto;
    }

    public void setComponents(final List<ComponentDtoV4> components) {
        this.components = components;
    }

    public void setContentId(final long contentId) {
        this.contentId = contentId;
    }

    public void setContentType(final String contentType) {
        this.contentType = contentType;
    }

    public void setContractAdInfoDto(final ContractAdInfoDto contractAdInfoDto) {
        this.contractAdInfoDto = contractAdInfoDto;
    }

    public void setDisAdId(long disAdId) {
        if (disAdId > 0) {
            if (this.stat == null) {
                this.stat = new HashMap();
            }
            this.stat.put("disAdId", String.valueOf(disAdId));
        }
    }

    public void setDisplayAdInfoDto(final DisplayAdInfoDto displayAdInfoDto) {
        this.displayAdInfoDto = displayAdInfoDto;
    }

    public void setEndTime(final long endTime) {
        this.endTime = endTime;
    }

    public void setExt(final Map<String, Object> ext) {
        this.ext = ext;
    }

    public void setId(final long id) {
        this.id = id;
    }

    public void setJumpUrl(final String jumpUrl) {
        this.jumpUrl = jumpUrl;
    }

    public void setOdsId(long odsId) {
        if (this.stat == null) {
            this.stat = new HashMap();
        }
        this.stat.put("ods_id", String.valueOf(odsId));
    }

    public void setRequestId(String requestId) {
        if (this.stat == null) {
            this.stat = new HashMap();
        }
        this.stat.put("requestId", requestId);
    }

    public void setStartTime(final long startTime) {
        this.startTime = startTime;
    }

    public void setStat(final Map<String, String> stat) {
        this.stat = stat;
    }

    public String toString() {
        return "SplashDtoV4(id=" + getId() + ", startTime=" + getStartTime() + ", endTime=" + getEndTime() + ", contentId=" + getContentId() + ", contentType=" + getContentType() + ", components=" + getComponents() + ", jumpUrl=" + getJumpUrl() + ", adInfo=" + getAdInfo() + ", ext=" + getExt() + ", stat=" + getStat() + ", adType=" + getAdType() + ", commonAdInfoDto=" + getCommonAdInfoDto() + ", displayAdInfoDto=" + getDisplayAdInfoDto() + ", contractAdInfoDto=" + getContractAdInfoDto() + ")";
    }
}
