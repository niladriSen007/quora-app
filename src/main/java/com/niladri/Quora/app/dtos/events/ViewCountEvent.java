package com.niladri.Quora.app.dtos.events;

import java.time.LocalDateTime;

import com.niladri.Quora.app.models.likes.TargetType;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ViewCountEvent {
  private String targetId;
  private TargetType targetType;
  private LocalDateTime timestamp;
}
