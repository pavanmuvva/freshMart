// src/main/java/com/example/demo/mapper/BannerMapper.java
package com.example.demo.dto;

import com.example.demo.dto.BannerDto;
import com.example.demo.dto.CtaDto;
import com.example.demo.entity.Banner;
import com.example.demo.entity.Cta;

public class BannerMapper {
    public static BannerDto toDto(Banner b) {
        if (b == null) return null;
        BannerDto d = new BannerDto();
        d.id = b.getId();
        d.image = b.getImage();
        d.title = b.getTitle();
        d.subtitle = b.getSubtitle();
        if (b.getCta() != null) {
            CtaDto c = new CtaDto();
            c.type = b.getCta().getType();
            c.label = b.getCta().getLabel();
            c.href = b.getCta().getHref();
            d.cta = c;
        }
        return d;
    }

    public static Banner toEntity(BannerDto d) {
        if (d == null) return null;
        Banner b = new Banner();
        b.setId(d.id);
        b.setImage(d.image);
        b.setTitle(d.title);
        b.setSubtitle(d.subtitle);
        if (d.cta != null) {
            Cta c = new Cta(d.cta.type, d.cta.label, d.cta.href);
            b.setCta(c);
        }
        return b;
    }

    public static void updateEntity(Banner existing, BannerDto d) {
        if (d.image != null) existing.setImage(d.image);
        if (d.title != null) existing.setTitle(d.title);
        if (d.subtitle != null) existing.setSubtitle(d.subtitle);
        if (d.cta != null) {
            Cta current = existing.getCta() == null ? new Cta() : existing.getCta();
            current.setType(d.cta.type);
            current.setLabel(d.cta.label);
            current.setHref(d.cta.href);
            existing.setCta(current);
        }
    }
}
