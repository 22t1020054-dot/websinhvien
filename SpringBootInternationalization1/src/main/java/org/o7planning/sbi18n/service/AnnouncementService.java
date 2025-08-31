package org.o7planning.sbi18n.service;

import org.o7planning.sbi18n.entity.AnnouncementDto;

import java.util.List;

public interface AnnouncementService {
	  List<AnnouncementDto> getAllAnnouncements();
	    void saveAnnouncement(AnnouncementDto announcementDto);
	    void deleteAnnouncement(Long id);
}
